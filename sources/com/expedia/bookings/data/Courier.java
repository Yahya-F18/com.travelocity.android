package com.expedia.bookings.data;

import com.expedia.cars.utils.CarSearchUrlQueryParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TNSRegisterUserDeviceRequestBody.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/data/Courier;", "", "group", "", CarSearchUrlQueryParams.PARAM_LANGID, "name", "token", "uniqueIdentifier", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGroup", "()Ljava/lang/String;", "getLangid", "getName", "getToken", "getUniqueIdentifier", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Courier {

    @NotNull
    private final String group;

    @NotNull
    private final String langid;

    @NotNull
    private final String name;

    @NotNull
    private final String token;

    @NotNull
    private final String uniqueIdentifier;

    public Courier(@NotNull String group, @NotNull String langid, @NotNull String name, @NotNull String token, @NotNull String uniqueIdentifier) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(langid, "langid");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(uniqueIdentifier, "uniqueIdentifier");
        this.group = group;
        this.langid = langid;
        this.name = name;
        this.token = token;
        this.uniqueIdentifier = uniqueIdentifier;
    }

    public static /* synthetic */ Courier copy$default(Courier courier, String str, String str2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = courier.group;
        }
        if ((i14 & 2) != 0) {
            str2 = courier.langid;
        }
        if ((i14 & 4) != 0) {
            str3 = courier.name;
        }
        if ((i14 & 8) != 0) {
            str4 = courier.token;
        }
        if ((i14 & 16) != 0) {
            str5 = courier.uniqueIdentifier;
        }
        String str6 = str5;
        String str7 = str3;
        return courier.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getGroup() {
        return this.group;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getLangid() {
        return this.langid;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getUniqueIdentifier() {
        return this.uniqueIdentifier;
    }

    @NotNull
    public final Courier copy(@NotNull String group, @NotNull String langid, @NotNull String name, @NotNull String token, @NotNull String uniqueIdentifier) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(langid, "langid");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(uniqueIdentifier, "uniqueIdentifier");
        return new Courier(group, langid, name, token, uniqueIdentifier);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Courier)) {
            return false;
        }
        Courier courier = (Courier) other;
        return Intrinsics.m123810e(this.group, courier.group) && Intrinsics.m123810e(this.langid, courier.langid) && Intrinsics.m123810e(this.name, courier.name) && Intrinsics.m123810e(this.token, courier.token) && Intrinsics.m123810e(this.uniqueIdentifier, courier.uniqueIdentifier);
    }

    @NotNull
    public final String getGroup() {
        return this.group;
    }

    @NotNull
    public final String getLangid() {
        return this.langid;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final String getUniqueIdentifier() {
        return this.uniqueIdentifier;
    }

    public int hashCode() {
        return (((((((this.group.hashCode() * 31) + this.langid.hashCode()) * 31) + this.name.hashCode()) * 31) + this.token.hashCode()) * 31) + this.uniqueIdentifier.hashCode();
    }

    @NotNull
    public String toString() {
        return "Courier(group=" + this.group + ", langid=" + this.langid + ", name=" + this.name + ", token=" + this.token + ", uniqueIdentifier=" + this.uniqueIdentifier + ")";
    }
}
