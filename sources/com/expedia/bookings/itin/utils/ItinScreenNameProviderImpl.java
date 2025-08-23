package com.expedia.bookings.itin.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinScreenNameProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \n2\u00020\u00012\u00020\u0002:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/ItinScreenNameProviderImpl;", "Lcom/expedia/bookings/itin/utils/ItinScreenNameProvider;", "Lcom/expedia/bookings/itin/utils/ItinScreenNameSetter;", "<init>", "()V", "setCurrentScreenName", "", "screenName", "Lcom/expedia/bookings/itin/utils/ScreenView;", "getCurrentScreenName", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinScreenNameProviderImpl implements ItinScreenNameProvider, ItinScreenNameSetter {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static ScreenView currentScreenName = ScreenView.UNKNOWN;

    /* compiled from: ItinScreenNameProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/ItinScreenNameProviderImpl$Companion;", "", "<init>", "()V", "currentScreenName", "Lcom/expedia/bookings/itin/utils/ScreenView;", "getCurrentScreenName", "()Lcom/expedia/bookings/itin/utils/ScreenView;", "setCurrentScreenName", "(Lcom/expedia/bookings/itin/utils/ScreenView;)V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ScreenView getCurrentScreenName() {
            return ItinScreenNameProviderImpl.currentScreenName;
        }

        public final void setCurrentScreenName(@NotNull ScreenView screenView) {
            Intrinsics.checkNotNullParameter(screenView, "<set-?>");
            ItinScreenNameProviderImpl.currentScreenName = screenView;
        }

        private Companion() {
        }
    }

    @Override // com.expedia.bookings.itin.utils.ItinScreenNameProvider
    @NotNull
    public ScreenView getCurrentScreenName() {
        return currentScreenName;
    }

    @Override // com.expedia.bookings.itin.utils.ItinScreenNameSetter
    public void setCurrentScreenName(@NotNull ScreenView screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        currentScreenName = screenName;
    }
}
