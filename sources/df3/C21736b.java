package df3;

import android.content.Context;
import android.util.TypedValue;
import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.search_experience.C18507R;
import kotlin.AbstractC7402n;
import kotlin.C7404o;
import kotlin.C7412s;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p197e2.LocaleList;
import p226f1.AbstractC26245g;
import p307i2.C33510a;
import p307i2.C33520k;
import p307i2.C33528s;
import p307i2.LineHeightStyle;
import p307i2.TextGeometricTransform;
import p307i2.TextIndent;
import p396l2.InterfaceC42755d;
import p724x1.PlatformTextStyle;
import p724x1.TextStyle;

/* compiled from: EGDSTeamButtonToggleCustomContentFontStyles.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0011\u001a\u00020\u000f8G¢\u0006\u0006\u001a\u0004\b\n\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u000f8G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, m122960d2 = {"Ldf3/b;", "", "<init>", "()V", "", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILandroidx/compose/runtime/a;I)F", "Lc2/n;", "b", "Lc2/n;", "getEGDSFontFamily", "()Lc2/n;", "EGDSFontFamily", "Lx1/v0;", "(Landroidx/compose/runtime/a;I)Lx1/v0;", "buttonToggleStackedBoldFont", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "buttonToggleStackedRegularFont", "search-experience_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: df3.b */
/* loaded from: classes9.dex */
public final class C21736b {

    /* renamed from: a */
    @NotNull
    public static final C21736b f75223a = new C21736b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AbstractC7402n EGDSFontFamily;

    static {
        int i14 = C18507R.font.light;
        FontWeight.Companion companion = FontWeight.INSTANCE;
        EGDSFontFamily = C7404o.m31131a(C7412s.m31148b(i14, companion.m31076b(), 0, 0, 12, null), C7412s.m31148b(C18507R.font.regular, companion.m31078d(), 0, 0, 12, null), C7412s.m31148b(C18507R.font.medium, companion.m31077c(), 0, 0, 12, null), C7412s.m31148b(C18507R.font.bold, companion.m31075a(), 0, 0, 12, null));
    }

    /* renamed from: a */
    public final float m63836a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        interfaceC3048a.mo12271u(-1735272050);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1735272050, i15, -1, "com.expediagroup.egds.components.search_experience.model.buttontoggle.EGDSTeamButtonToggleCustomContentFontStyles.applyDimension (EGDSTeamButtonToggleCustomContentFontStyles.kt:17)");
        }
        float fApplyDimension = TypedValue.applyDimension(2, i14, ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getDisplayMetrics());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fApplyDimension;
    }

    @JvmName
    @NotNull
    /* renamed from: b */
    public final TextStyle m63837b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-115630570);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-115630570, i14, -1, "com.expediagroup.egds.components.search_experience.model.buttontoggle.EGDSTeamButtonToggleCustomContentFontStyles.<get-buttonToggleStackedBoldFont> (EGDSTeamButtonToggleCustomContentFontStyles.kt:23)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C21736b c21736b = f75223a;
        long jMo6762q = interfaceC42755d.mo6762q(c21736b.m63836a(16, interfaceC3048a, 54));
        TextStyle textStyle = new TextStyle(0L, interfaceC42755d.mo6762q(c21736b.m63836a(12, interfaceC3048a, 54)), fontWeight, (C7423y) null, (C7424z) null, EGDSFontFamily, (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, 0, 0, jMo6762q, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (C33528s) null, 16642009, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: c */
    public final TextStyle m63838c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(941432694);
        if (C3049b.m12463J()) {
            C3049b.m12472S(941432694, i14, -1, "com.expediagroup.egds.components.search_experience.model.buttontoggle.EGDSTeamButtonToggleCustomContentFontStyles.<get-buttonToggleStackedRegularFont> (EGDSTeamButtonToggleCustomContentFontStyles.kt:35)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C21736b c21736b = f75223a;
        long jMo6762q = interfaceC42755d.mo6762q(c21736b.m63836a(16, interfaceC3048a, 54));
        TextStyle textStyle = new TextStyle(0L, interfaceC42755d.mo6762q(c21736b.m63836a(12, interfaceC3048a, 54)), fontWeight, (C7423y) null, (C7424z) null, EGDSFontFamily, (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, 0, 0, jMo6762q, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (C33528s) null, 16642009, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyle;
    }
}
