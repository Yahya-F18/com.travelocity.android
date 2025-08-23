package com.expedia.communications.p109vm;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessagePreviewsViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/communications/vm/MessagePreviewsEvent;", "", "<init>", "()V", "RefreshScreen", "Lcom/expedia/communications/vm/MessagePreviewsEvent$RefreshScreen;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class MessagePreviewsEvent {
    public static final int $stable = 0;

    /* compiled from: MessagePreviewsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/communications/vm/MessagePreviewsEvent$RefreshScreen;", "Lcom/expedia/communications/vm/MessagePreviewsEvent;", "<init>", "()V", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RefreshScreen extends MessagePreviewsEvent {
        public static final int $stable = 0;

        @NotNull
        public static final RefreshScreen INSTANCE = new RefreshScreen();

        private RefreshScreen() {
            super(null);
        }
    }

    public /* synthetic */ MessagePreviewsEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MessagePreviewsEvent() {
    }
}
