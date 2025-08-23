package com.expedia.bookings.launch.profilecompleteness;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56354o;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66281s2;

/* compiled from: ProfileCompletenessPayloadData.kt */
@kotlin.Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002('B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J$\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0016R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010!\u0012\u0004\b&\u0010$\u001a\u0004\b%\u0010\u0016¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/launch/profilecompleteness/Experience;", "", "", "pageName", "pageNameDetailed", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$project_travelocityRelease", "(Lcom/expedia/bookings/launch/profilecompleteness/Experience;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/launch/profilecompleteness/Experience;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPageName", "getPageName$annotations", "()V", "getPageNameDetailed", "getPageNameDetailed$annotations", "Companion", "$serializer", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class Experience {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String pageName;

    @NotNull
    private final String pageNameDetailed;

    /* compiled from: ProfileCompletenessPayloadData.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/launch/profilecompleteness/Experience$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/launch/profilecompleteness/Experience;", "serializer", "()Lnw3/d;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<Experience> serializer() {
            return Experience$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Experience() {
        this((String) null, (String) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ Experience copy$default(Experience experience, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = experience.pageName;
        }
        if ((i14 & 2) != 0) {
            str2 = experience.pageNameDetailed;
        }
        return experience.copy(str, str2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$project_travelocityRelease(Experience self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        if (output.mo196960F(serialDesc, 0) || !Intrinsics.m123810e(self.pageName, "Home")) {
            output.mo196984w(serialDesc, 0, self.pageName);
        }
        if (!output.mo196960F(serialDesc, 1) && Intrinsics.m123810e(self.pageNameDetailed, ProfileCompletenessPayloadDataKt.PAGE_NAME_DETAILED_TEXT)) {
            return;
        }
        output.mo196984w(serialDesc, 1, self.pageNameDetailed);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPageNameDetailed() {
        return this.pageNameDetailed;
    }

    @NotNull
    public final Experience copy(@NotNull String pageName, @NotNull String pageNameDetailed) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(pageNameDetailed, "pageNameDetailed");
        return new Experience(pageName, pageNameDetailed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Experience)) {
            return false;
        }
        Experience experience = (Experience) other;
        return Intrinsics.m123810e(this.pageName, experience.pageName) && Intrinsics.m123810e(this.pageNameDetailed, experience.pageNameDetailed);
    }

    @NotNull
    public final String getPageName() {
        return this.pageName;
    }

    @NotNull
    public final String getPageNameDetailed() {
        return this.pageNameDetailed;
    }

    public int hashCode() {
        return (this.pageName.hashCode() * 31) + this.pageNameDetailed.hashCode();
    }

    @NotNull
    public String toString() {
        return "Experience(pageName=" + this.pageName + ", pageNameDetailed=" + this.pageNameDetailed + ")";
    }

    public /* synthetic */ Experience(int i14, String str, String str2, C66281s2 c66281s2) {
        this.pageName = (i14 & 1) == 0 ? "Home" : str;
        if ((i14 & 2) == 0) {
            this.pageNameDetailed = ProfileCompletenessPayloadDataKt.PAGE_NAME_DETAILED_TEXT;
        } else {
            this.pageNameDetailed = str2;
        }
    }

    public Experience(@NotNull String pageName, @NotNull String pageNameDetailed) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(pageNameDetailed, "pageNameDetailed");
        this.pageName = pageName;
        this.pageNameDetailed = pageNameDetailed;
    }

    public /* synthetic */ Experience(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "Home" : str, (i14 & 2) != 0 ? ProfileCompletenessPayloadDataKt.PAGE_NAME_DETAILED_TEXT : str2);
    }

    @InterfaceC56354o("page_name")
    public static /* synthetic */ void getPageName$annotations() {
    }

    @InterfaceC56354o("page_name_detailed")
    public static /* synthetic */ void getPageNameDetailed$annotations() {
    }
}
