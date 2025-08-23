package com.expedia.bookings.profile;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProfileIdentifier.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/profile/ProfileIdentifier;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "TSA", "PERSONAL_DETAILS", "FLIGHT_PREFERENCES", "FFM", "PASSPORT", "DELETE_ACCOUNT", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProfileIdentifier {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ProfileIdentifier[] $VALUES;

    @NotNull
    private final String id;
    public static final ProfileIdentifier TSA = new ProfileIdentifier("TSA", 0, "TSA_ID");
    public static final ProfileIdentifier PERSONAL_DETAILS = new ProfileIdentifier("PERSONAL_DETAILS", 1, "PERSONAL_DETAILS_ID");
    public static final ProfileIdentifier FLIGHT_PREFERENCES = new ProfileIdentifier("FLIGHT_PREFERENCES", 2, "FLIGHT_PREFERENCES_ID");
    public static final ProfileIdentifier FFM = new ProfileIdentifier("FFM", 3, "FFM_ID");
    public static final ProfileIdentifier PASSPORT = new ProfileIdentifier("PASSPORT", 4, "PASSPORT_ID");
    public static final ProfileIdentifier DELETE_ACCOUNT = new ProfileIdentifier("DELETE_ACCOUNT", 5, "DELETE_ACCOUNT");

    private static final /* synthetic */ ProfileIdentifier[] $values() {
        return new ProfileIdentifier[]{TSA, PERSONAL_DETAILS, FLIGHT_PREFERENCES, FFM, PASSPORT, DELETE_ACCOUNT};
    }

    static {
        ProfileIdentifier[] profileIdentifierArr$values = $values();
        $VALUES = profileIdentifierArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(profileIdentifierArr$values);
    }

    private ProfileIdentifier(String str, int i14, String str2) {
        this.id = str2;
    }

    @NotNull
    public static EnumEntries<ProfileIdentifier> getEntries() {
        return $ENTRIES;
    }

    public static ProfileIdentifier valueOf(String str) {
        return (ProfileIdentifier) Enum.valueOf(ProfileIdentifier.class, str);
    }

    public static ProfileIdentifier[] values() {
        return (ProfileIdentifier[]) $VALUES.clone();
    }

    @NotNull
    public final String getId() {
        return this.id;
    }
}
