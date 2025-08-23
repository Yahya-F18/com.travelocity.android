package qr1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.uh1;
import md0.vh1;
import md0.wh1;
import org.jetbrains.annotations.NotNull;

/* compiled from: IconData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011R\u001a\u0010\u001d\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u0012\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lqr1/d;", "", "", "token", "contentDescription", "Lmd0/uh1;", "iconSize", "Lmd0/wh1;", "theme", "Lmd0/vh1;", "spotLight", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/uh1;Lmd0/wh1;Lmd0/vh1;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "()Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/wh1;", "d", "()Lmd0/wh1;", "Lmd0/vh1;", "()Lmd0/vh1;", "e", "", "I", "()I", "size", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qr1.d */
/* loaded from: classes18.dex */
public final class C62959d {

    /* renamed from: g */
    public static final int f251130g = 0;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String token;

    /* renamed from: b, reason: from kotlin metadata */
    public final String contentDescription;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final wh1 theme;

    /* renamed from: d, reason: from kotlin metadata */
    public final vh1 spotLight;

    /* renamed from: e, reason: from kotlin metadata */
    public final String title;

    /* renamed from: f, reason: from kotlin metadata */
    public final int size;

    public C62959d(@NotNull String token, String str, @NotNull uh1 iconSize, @NotNull wh1 theme, vh1 vh1Var, String str2) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(iconSize, "iconSize");
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.token = token;
        this.contentDescription = str;
        this.theme = theme;
        this.spotLight = vh1Var;
        this.title = str2;
        this.size = C62963h.m195967h(iconSize);
    }

    /* renamed from: a, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: b, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    /* renamed from: c, reason: from getter */
    public final vh1 getSpotLight() {
        return this.spotLight;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final wh1 getTheme() {
        return this.theme;
    }

    /* renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    public /* synthetic */ C62959d(String str, String str2, uh1 uh1Var, wh1 wh1Var, vh1 vh1Var, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, uh1Var, (i14 & 8) != 0 ? wh1.UNKNOWN__ : wh1Var, (i14 & 16) != 0 ? null : vh1Var, (i14 & 32) != 0 ? null : str3);
    }
}
