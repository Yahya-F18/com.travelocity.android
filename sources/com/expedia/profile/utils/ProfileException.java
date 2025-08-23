package com.expedia.profile.utils;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileException.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lcom/expedia/profile/utils/ProfileException;", "", GrowthMobileProviderImpl.MESSAGE, "", "errorScreenType", "Lcom/expedia/profile/utils/ProfileException$ShowErrorScreenType;", "<init>", "(Ljava/lang/String;Lcom/expedia/profile/utils/ProfileException$ShowErrorScreenType;)V", "getMessage", "()Ljava/lang/String;", "getErrorScreenType", "()Lcom/expedia/profile/utils/ProfileException$ShowErrorScreenType;", "ShowErrorScreenType", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileException extends Throwable {
    public static final int $stable = 0;

    @NotNull
    private final ShowErrorScreenType errorScreenType;

    @NotNull
    private final String message;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ProfileException.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/profile/utils/ProfileException$ShowErrorScreenType;", "", "<init>", "(Ljava/lang/String;I)V", "FULL", "EMBEDDED", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ShowErrorScreenType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ShowErrorScreenType[] $VALUES;
        public static final ShowErrorScreenType FULL = new ShowErrorScreenType("FULL", 0);
        public static final ShowErrorScreenType EMBEDDED = new ShowErrorScreenType("EMBEDDED", 1);

        private static final /* synthetic */ ShowErrorScreenType[] $values() {
            return new ShowErrorScreenType[]{FULL, EMBEDDED};
        }

        static {
            ShowErrorScreenType[] showErrorScreenTypeArr$values = $values();
            $VALUES = showErrorScreenTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(showErrorScreenTypeArr$values);
        }

        private ShowErrorScreenType(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<ShowErrorScreenType> getEntries() {
            return $ENTRIES;
        }

        public static ShowErrorScreenType valueOf(String str) {
            return (ShowErrorScreenType) Enum.valueOf(ShowErrorScreenType.class, str);
        }

        public static ShowErrorScreenType[] values() {
            return (ShowErrorScreenType[]) $VALUES.clone();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileException(@NotNull String message, @NotNull ShowErrorScreenType errorScreenType) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(errorScreenType, "errorScreenType");
        this.message = message;
        this.errorScreenType = errorScreenType;
    }

    @NotNull
    public final ShowErrorScreenType getErrorScreenType() {
        return this.errorScreenType;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String getMessage() {
        return this.message;
    }
}
