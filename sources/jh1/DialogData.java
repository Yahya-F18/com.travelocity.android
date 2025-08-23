package jh1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXCarouselDataModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0017\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Ljh1/c;", "", "", "title", "subTitle", "closeText", "Lke/l;", "closeAnalytics", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lke/l;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getCloseText", "Lke/l;", "()Lke/l;", "e", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jh1.c, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DialogData {

    /* renamed from: f */
    public static final int f140702f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String subTitle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String closeText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics closeAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clientSideAnalytics;

    public DialogData(String str, String str2, String str3, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2) {
        this.title = str;
        this.subTitle = str2;
        this.closeText = str3;
        this.closeAnalytics = clientSideAnalytics;
        this.clientSideAnalytics = clientSideAnalytics2;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getClientSideAnalytics() {
        return this.clientSideAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getCloseAnalytics() {
        return this.closeAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DialogData)) {
            return false;
        }
        DialogData dialogData = (DialogData) other;
        return Intrinsics.m123810e(this.title, dialogData.title) && Intrinsics.m123810e(this.subTitle, dialogData.subTitle) && Intrinsics.m123810e(this.closeText, dialogData.closeText) && Intrinsics.m123810e(this.closeAnalytics, dialogData.closeAnalytics) && Intrinsics.m123810e(this.clientSideAnalytics, dialogData.clientSideAnalytics);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.closeText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.closeAnalytics;
        int iHashCode4 = (iHashCode3 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.clientSideAnalytics;
        return iHashCode4 + (clientSideAnalytics2 != null ? clientSideAnalytics2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DialogData(title=" + this.title + ", subTitle=" + this.subTitle + ", closeText=" + this.closeText + ", closeAnalytics=" + this.closeAnalytics + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
    }

    public /* synthetic */ DialogData(String str, String str2, String str3, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, clientSideAnalytics, (i14 & 16) != 0 ? null : clientSideAnalytics2);
    }
}
