package com.p063eg.clickstream.android;

import androidx.view.InterfaceC4147w;
import com.p063eg.clickstream.event.AppBackgroundEvent;
import com.p063eg.clickstream.event.AppClosedEvent;
import com.p063eg.clickstream.event.AppForegroundEvent;
import com.p063eg.clickstream.event.AppOpenEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;

/* compiled from: ApplicationLifecycleEventProcessor.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lcom/eg/clickstream/android/ApplicationLifecycleEventProcessor;", "Landroidx/lifecycle/w;", "Lcom/eg/clickstream/android/ApplicationLifecycleEventProcessor$LifecycleTracker;", "lifecycleTracker", "<init>", "(Lcom/eg/clickstream/android/ApplicationLifecycleEventProcessor$LifecycleTracker;)V", "", "applicationStarted", "()V", "applicationForeground", "applicationBackground", "applicationClosed", "Lcom/eg/clickstream/android/ApplicationLifecycleEventProcessor$LifecycleTracker;", "LifecycleTracker", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class ApplicationLifecycleEventProcessor implements InterfaceC4147w {

    @NotNull
    private final LifecycleTracker lifecycleTracker;

    /* compiled from: ApplicationLifecycleEventProcessor.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0014H\u0016J\b\u0010\u0018\u001a\u00020\u0014H\u0016J\b\u0010\u0019\u001a\u00020\u0014H\u0016J\b\u0010\u001a\u001a\u00020\u0014H\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001b"}, m122960d2 = {"Lcom/eg/clickstream/android/ApplicationLifecycleEventProcessor$LifecycleTracker;", "", "openEventBuilder", "Lcom/eg/clickstream/event/AppOpenEvent$Builder;", "closedEventBuilder", "Lcom/eg/clickstream/event/AppClosedEvent$Builder;", "foregroundEventBuilder", "Lcom/eg/clickstream/event/AppForegroundEvent$Builder;", "backgroundEventBuilder", "Lcom/eg/clickstream/event/AppBackgroundEvent$Builder;", "(Lcom/eg/clickstream/event/AppOpenEvent$Builder;Lcom/eg/clickstream/event/AppClosedEvent$Builder;Lcom/eg/clickstream/event/AppForegroundEvent$Builder;Lcom/eg/clickstream/event/AppBackgroundEvent$Builder;)V", "getBackgroundEventBuilder", "()Lcom/eg/clickstream/event/AppBackgroundEvent$Builder;", "getClosedEventBuilder", "()Lcom/eg/clickstream/event/AppClosedEvent$Builder;", "getForegroundEventBuilder", "()Lcom/eg/clickstream/event/AppForegroundEvent$Builder;", "getOpenEventBuilder", "()Lcom/eg/clickstream/event/AppOpenEvent$Builder;", "dumpsterFire", "", "throwable", "", "trackApplicationBackground", "trackApplicationClosed", "trackApplicationForeground", "trackApplicationOpened", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static class LifecycleTracker {

        @NotNull
        private final AppBackgroundEvent.Builder backgroundEventBuilder;

        @NotNull
        private final AppClosedEvent.Builder closedEventBuilder;

        @NotNull
        private final AppForegroundEvent.Builder foregroundEventBuilder;

        @NotNull
        private final AppOpenEvent.Builder openEventBuilder;

        public LifecycleTracker(@NotNull AppOpenEvent.Builder openEventBuilder, @NotNull AppClosedEvent.Builder closedEventBuilder, @NotNull AppForegroundEvent.Builder foregroundEventBuilder, @NotNull AppBackgroundEvent.Builder backgroundEventBuilder) {
            Intrinsics.checkNotNullParameter(openEventBuilder, "openEventBuilder");
            Intrinsics.checkNotNullParameter(closedEventBuilder, "closedEventBuilder");
            Intrinsics.checkNotNullParameter(foregroundEventBuilder, "foregroundEventBuilder");
            Intrinsics.checkNotNullParameter(backgroundEventBuilder, "backgroundEventBuilder");
            this.openEventBuilder = openEventBuilder;
            this.closedEventBuilder = closedEventBuilder;
            this.foregroundEventBuilder = foregroundEventBuilder;
            this.backgroundEventBuilder = backgroundEventBuilder;
        }

        private final void dumpsterFire(Throwable throwable) {
            C78546a.m246635e(throwable, "application lifecycle event tracking failed", new Object[0]);
        }

        @NotNull
        public final AppBackgroundEvent.Builder getBackgroundEventBuilder() {
            return this.backgroundEventBuilder;
        }

        @NotNull
        public final AppClosedEvent.Builder getClosedEventBuilder() {
            return this.closedEventBuilder;
        }

        @NotNull
        public final AppForegroundEvent.Builder getForegroundEventBuilder() {
            return this.foregroundEventBuilder;
        }

        @NotNull
        public final AppOpenEvent.Builder getOpenEventBuilder() {
            return this.openEventBuilder;
        }

        public void trackApplicationBackground() {
            try {
                this.backgroundEventBuilder.page_name("Application").track();
            } catch (Throwable th4) {
                dumpsterFire(th4);
            }
        }

        public void trackApplicationClosed() {
            try {
                this.closedEventBuilder.page_name("Application").track();
            } catch (Throwable th4) {
                dumpsterFire(th4);
            }
        }

        public void trackApplicationForeground() {
            try {
                this.foregroundEventBuilder.page_name("Application").track();
            } catch (Throwable th4) {
                dumpsterFire(th4);
            }
        }

        public void trackApplicationOpened() {
            try {
                this.openEventBuilder.page_name("Home").track();
            } catch (Throwable th4) {
                dumpsterFire(th4);
            }
        }
    }

    public ApplicationLifecycleEventProcessor(@NotNull LifecycleTracker lifecycleTracker) {
        Intrinsics.checkNotNullParameter(lifecycleTracker, "lifecycleTracker");
        this.lifecycleTracker = lifecycleTracker;
    }

    public final void applicationBackground() {
        this.lifecycleTracker.trackApplicationBackground();
    }

    public final void applicationClosed() {
        this.lifecycleTracker.trackApplicationClosed();
    }

    public final void applicationForeground() {
        this.lifecycleTracker.trackApplicationForeground();
    }

    public final void applicationStarted() {
        this.lifecycleTracker.trackApplicationOpened();
    }
}
