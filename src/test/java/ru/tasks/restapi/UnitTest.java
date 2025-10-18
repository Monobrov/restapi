package ru.tasks.restapi;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.ScopedMock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.tasks.restapi.data.Notification;
import ru.tasks.restapi.data.Task;
import ru.tasks.restapi.data.User;
import ru.tasks.restapi.data.model.TaskDto;
import ru.tasks.restapi.data.model.UserDto;
import ru.tasks.restapi.repo.NotificationRepo;
import ru.tasks.restapi.repo.TaskRepo;
import ru.tasks.restapi.repo.UserRepo;
import ru.tasks.restapi.service.NotificationService;
import ru.tasks.restapi.service.TaskService;
import ru.tasks.restapi.service.UserService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.CALLS_REAL_METHODS;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UnitTest {

    @Mock
    NotificationRepo notificationRepo;
    @Mock
    TaskRepo taskRepo;
    @Mock
    UserRepo userRepo;

    @InjectMocks
    NotificationService notificationService;
    @InjectMocks
    TaskService taskService;
    @InjectMocks
    UserService userService;

    MockedStatic<Utils> utilsStatic;
    MockedStatic<LocalDateTime> timeStatic;

    @AfterEach
    void close() {
        Optional.ofNullable(utilsStatic).ifPresent(ScopedMock::close);
        Optional.ofNullable(timeStatic).ifPresent(ScopedMock::close);
    }

    @Nested
    class NotificationServiceTests {

        @Test
        void findByUserId() {
            String userId = "u1";
            List<Notification> expected = List.of(new Notification(), new Notification());
            when(notificationRepo.findByUserId(userId)).thenReturn(expected);

            List<Notification> result = notificationService.findByUserId(userId);

            assertThat(result).isSameAs(expected);
            verify(notificationRepo).findByUserId(userId);
            verifyNoMoreInteractions(notificationRepo);
        }

        @Test
        void findByUserIdPending() {
            String userId = "u2";
            List<Notification> expected = List.of(new Notification());
            when(notificationRepo.findByUserIdPending(userId)).thenReturn(expected);

            List<Notification> result = notificationService.findByUserIdPending(userId);

            assertThat(result).isSameAs(expected);
            verify(notificationRepo).findByUserIdPending(userId);
            verifyNoMoreInteractions(notificationRepo);
        }

        @Test
        void save() {
            Notification n = new Notification();
            when(notificationRepo.save(n)).thenReturn(n);

            Notification saved = notificationService.save(n);

            assertThat(saved).isSameAs(n);
            verify(notificationRepo).save(n);
            verifyNoMoreInteractions(notificationRepo);
        }
    }

    @Nested
    class TaskServiceTests {

        @Test
        void findByUserId() {
            String userId = "me";
            List<Task> expected = List.of(new Task(), new Task(), new Task());
            when(taskRepo.findByUserId(userId)).thenReturn(expected);

            List<Task> result = taskService.findByUserId(userId);

            assertThat(result).isSameAs(expected);
            verify(taskRepo).findByUserId(userId);
            verifyNoMoreInteractions(taskRepo);
        }

        @Test
        void findByUserIdPending() {
            String userId = "me";
            List<Task> expected = List.of(new Task());
            when(taskRepo.findByUserIdPending(userId)).thenReturn(expected);

            List<Task> result = taskService.findByUserIdPending(userId);

            assertThat(result).isSameAs(expected);
            verify(taskRepo).findByUserIdPending(userId);
            verifyNoMoreInteractions(taskRepo);
        }

        @Test
        void save() {
            UUID fixedId = UUID.fromString("aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee");
            LocalDateTime fixedNow = LocalDateTime.of(2024, 5, 10, 12, 34, 56);

            utilsStatic = mockStatic(Utils.class);
            utilsStatic.when(Utils::randomId).thenReturn(fixedId);

            timeStatic = mockStatic(LocalDateTime.class, CALLS_REAL_METHODS);
            timeStatic.when(LocalDateTime::now).thenReturn(fixedNow);

            TaskDto dto = new TaskDto();
            dto.setUserId("u-123");
            dto.setTitle("Title");
            dto.setTarget(fixedNow);

            ArgumentCaptor<Task> captor = ArgumentCaptor.forClass(Task.class);
            when(taskRepo.save(any(Task.class))).thenAnswer(inv -> inv.getArgument(0));

            Task saved = taskService.save(dto);

            verify(taskRepo).save(captor.capture());
            Task toSave = captor.getValue();

            assertThat(toSave.getId()).isEqualTo(fixedId);
            assertThat(toSave.getUserId()).isEqualTo("u-123");
            assertThat(toSave.getTitle()).isEqualTo("Title");
            assertThat(toSave.getTarget()).isEqualTo(fixedNow);
            assertThat(toSave.isFinished()).isFalse();
            assertThat(toSave.isDeleted()).isFalse();
            assertThat(toSave.getCreated()).isEqualTo(fixedNow);

            assertThat(saved).isEqualTo(toSave);

            utilsStatic.verify(Utils::randomId);
            timeStatic.verify(LocalDateTime::now, times(2));
            verifyNoMoreInteractions(taskRepo);
        }

        @Test
        void delete() {
            UUID id = UUID.randomUUID();

            taskService.delete(id);

            verify(taskRepo).delete(id);
            verifyNoMoreInteractions(taskRepo);
        }
    }

    @Nested
    class UserServiceTests {

        @Test
        void register() {
            UUID fixedId = UUID.fromString("11111111-2222-3333-4444-555555555555");
            utilsStatic = mockStatic(Utils.class);
            utilsStatic.when(Utils::randomId).thenReturn(fixedId);

            UserDto dto = new UserDto();
            dto.setLogin("me");

            when(userRepo.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

            User saved = userService.register(dto);

            ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
            verify(userRepo).save(captor.capture());
            User toSave = captor.getValue();

            assertThat(toSave.getId()).isEqualTo(fixedId);
            assertThat(toSave.getLogin()).isEqualTo("me");
            assertThat(saved).isEqualTo(toSave);

            utilsStatic.verify(Utils::randomId);
            verifyNoMoreInteractions(userRepo);
        }

        @Test
        void login() {
            when(userRepo.findByLogin("me")).thenReturn(new User());

            User u = userService.login("me");

            assertThat(u).isNotNull();
            verify(userRepo).findByLogin("me");
            verifyNoMoreInteractions(userRepo);
        }
    }
}
