package kotlin;

import android.content.Context;
import android.util.TypedValue;
import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expedia.p125lx.common.MapConstants;
import com.expediagroup.egds.tokens.C18520e;
import io.ably.lib.transport.Defaults;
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
import p307i2.C33514e;
import p307i2.C33515f;
import p307i2.C33519j;
import p307i2.C33520k;
import p307i2.C33521l;
import p307i2.C33528s;
import p307i2.LineHeightStyle;
import p307i2.TextGeometricTransform;
import p307i2.TextIndent;
import p396l2.InterfaceC42755d;
import p724x1.PlatformTextStyle;
import p724x1.TextStyle;

/* compiled from: EGDSFontStyles.kt */
@Metadata(m122959d1 = {"\u0000+\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0003\b¾\u0001\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u000f\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0015\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0017\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000eR\u0011\u0010\u0019\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000eR\u0011\u0010\u001b\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000eR\u0011\u0010\u001d\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u000eR\u0011\u0010\u001f\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u000eR\u0011\u0010!\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b \u0010\u000eR\u0011\u0010#\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\"\u0010\u000eR\u0011\u0010%\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b$\u0010\u000eR\u0011\u0010'\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b&\u0010\u000eR\u0011\u0010)\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b(\u0010\u000eR\u0011\u0010+\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b*\u0010\u000eR\u0011\u0010-\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b,\u0010\u000eR\u0011\u0010/\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b.\u0010\u000eR\u0011\u00101\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b0\u0010\u000eR\u0011\u00103\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b2\u0010\u000eR\u0011\u00105\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b4\u0010\u000eR\u0011\u00107\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b6\u0010\u000eR\u0011\u00109\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b8\u0010\u000eR\u0011\u0010;\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b:\u0010\u000eR\u0011\u0010=\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b<\u0010\u000eR\u0011\u0010?\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b>\u0010\u000eR\u0011\u0010A\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b@\u0010\u000eR\u0011\u0010C\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bB\u0010\u000eR\u0011\u0010E\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bD\u0010\u000eR\u0011\u0010G\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bF\u0010\u000eR\u0011\u0010I\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bH\u0010\u000eR\u0011\u0010K\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bJ\u0010\u000eR\u0011\u0010M\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bL\u0010\u000eR\u0011\u0010O\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bN\u0010\u000eR\u0011\u0010Q\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bP\u0010\u000eR\u0011\u0010S\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bR\u0010\u000eR\u0011\u0010U\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bT\u0010\u000eR\u0011\u0010W\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bV\u0010\u000eR\u0011\u0010Y\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bX\u0010\u000eR\u0011\u0010[\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bZ\u0010\u000eR\u0011\u0010]\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\\\u0010\u000eR\u0011\u0010_\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b^\u0010\u000eR\u0011\u0010a\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b`\u0010\u000eR\u0011\u0010c\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bb\u0010\u000eR\u0011\u0010e\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bd\u0010\u000eR\u0011\u0010g\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bf\u0010\u000eR\u0011\u0010i\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bh\u0010\u000eR\u0011\u0010k\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bj\u0010\u000eR\u0011\u0010m\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bl\u0010\u000eR\u0011\u0010o\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bn\u0010\u000eR\u0011\u0010q\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bp\u0010\u000eR\u0011\u0010s\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\br\u0010\u000eR\u0011\u0010u\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bt\u0010\u000eR\u0011\u0010w\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bv\u0010\u000eR\u0011\u0010y\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bx\u0010\u000eR\u0011\u0010{\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bz\u0010\u000eR\u0011\u0010}\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b|\u0010\u000eR\u0011\u0010\u007f\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b~\u0010\u000eR\u0013\u0010\u0081\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010\u000eR\u0013\u0010\u0083\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010\u000eR\u0013\u0010\u0085\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010\u000eR\u0013\u0010\u0087\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010\u000eR\u0013\u0010\u0089\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b\u0088\u0001\u0010\u000eR\u0013\u0010\u008b\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b\u008a\u0001\u0010\u000eR\u0013\u0010\u008d\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b\u008c\u0001\u0010\u000eR\u0013\u0010\u008f\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b\u008e\u0001\u0010\u000eR\u0013\u0010\u0091\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b\u0090\u0001\u0010\u000eR\u0013\u0010\u0093\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010\u000eR\u0013\u0010\u0095\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010\u000eR\u0013\u0010\u0097\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b\u0096\u0001\u0010\u000eR\u0013\u0010\u0099\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b\u0098\u0001\u0010\u000eR\u0013\u0010\u009b\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010\u000eR\u0013\u0010\u009d\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b\u009c\u0001\u0010\u000eR\u0013\u0010\u009f\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010\u000eR\u0013\u0010¡\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b \u0001\u0010\u000eR\u0013\u0010£\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b¢\u0001\u0010\u000eR\u0013\u0010¥\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b¤\u0001\u0010\u000eR\u0013\u0010§\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b¦\u0001\u0010\u000eR\u0013\u0010©\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b¨\u0001\u0010\u000eR\u0013\u0010«\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\bª\u0001\u0010\u000eR\u0013\u0010\u00ad\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b¬\u0001\u0010\u000eR\u0013\u0010¯\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b®\u0001\u0010\u000eR\u0013\u0010±\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b°\u0001\u0010\u000eR\u0013\u0010³\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b²\u0001\u0010\u000eR\u0013\u0010µ\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b´\u0001\u0010\u000eR\u0013\u0010·\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010\u000eR\u0013\u0010¹\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b¸\u0001\u0010\u000eR\u0013\u0010»\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\bº\u0001\u0010\u000eR\u0013\u0010½\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b¼\u0001\u0010\u000eR\u0013\u0010¿\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010\u000eR\u0013\u0010Á\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\bÀ\u0001\u0010\u000eR\u0013\u0010Ã\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\bÂ\u0001\u0010\u000eR\u0013\u0010Å\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\bÄ\u0001\u0010\u000eR\u0013\u0010Ç\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\bÆ\u0001\u0010\u000eR\u0013\u0010É\u0001\u001a\u00020\f8G¢\u0006\u0007\u001a\u0005\bÈ\u0001\u0010\u000e¨\u0006Ê\u0001"}, m122960d2 = {"Ltf3/f;", "", "<init>", "()V", "", "value", "", "b", "(ILandroidx/compose/runtime/a;I)F", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(DLandroidx/compose/runtime/a;I)F", "Lx1/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)Lx1/v0;", "avatarExtraLargeFont", "d", "avatarLargeFont", "e", "avatarMediumFont", PhoneLaunchActivity.TAG, "avatarSmallFont", "g", "badgeLargeFont", "h", "badgeNotificationCountFont", "i", "badgeSmallFont", "j", "bannerDescriptionFont", "k", "bannerHeadingFont", "l", "bannerLinkDefaultFont", "m", "buttonToggleInlineRegularFont", "n", "buttonToggleStackedBoldFont", "o", "buttonToggleStackedRegularFont", "p", "calendarMonthNameFont", "q", "cardFeaturedHeaderFont", "r", "checkboxDescriptionFont", "s", "checkboxErrorFont", "t", "checkboxLabelFont", "u", "checkboxLabelRequiredIndicatorFont", Defaults.ABLY_VERSION_PARAM, "checkboxPriceFont", "w", "dateRangeDateFont", "x", "dateRangePositivePriceFont", "y", "dateRangePriceFont", "z", "dateSelectorPlaybackFont", "A", "dialogHeadingFont", "B", "dialogParagraphFont", "C", "font100Bold", "D", "font100Regular", "E", "font200Bold", "F", "font200Medium", "G", "font200Regular", "H", "font300Bold", "I", "font300BoldUnderline", "J", "font300Medium", "K", "font300Regular", "L", "font300RegularUnderline", "M", "font400Bold", "N", "font400BoldUnderline", "O", "font400Medium", "P", "font400Regular", "Q", "font400RegularUnderline", "R", "font800Medium", "S", "groupedFieldLabelRequiredIndicatorFont", "T", "inputErrorMsgFont", "U", "inputFloatedLabelFont", "V", "inputInstructionsFont", "W", "inputLabelFont", "X", "inputPlaceholderFont", "Y", "inputValueFont", "Z", "linkInlineLargeDefaultFont", "a0", "linkInlineMediumDefaultFont", "b0", "linkInlineSmallDefaultFont", "c0", "linkLargeDefaultFont", "d0", "linkMediumDefaultFont", "e0", "linkSmallDefaultFont", "f0", "list1Font", "g0", "list2Font", "h0", "list3Font", "i0", "mapPinLabelFont", "j0", "mapPinPlaceFont", "k0", "mapPinProductFocalLabelFont", "l0", "mapPinProductFocalSubLabelFont", "m0", "mapPinProductFont", "n0", "menuListItemFont", "o0", "menuListTitleFont", "p0", "moreInfoTriggerLargeBoldDefaultFont", "q0", "moreInfoTriggerLargeRegularDefaultFont", "r0", "moreInfoTriggerMediumBoldDefaultFont", "s0", "moreInfoTriggerMediumRegularDefaultFont", "t0", "moreInfoTriggerSmallBoldDefaultFont", "u0", "moreInfoTriggerSmallRegularDefaultFont", "v0", "pillLabelFont", "w0", "progressBarLabelFont", "x0", "progressBarValueFont", "y0", "radioButtonDescriptionFont", "z0", "radioButtonErrorFont", "A0", "radioButtonLabelFont", "B0", "radioButtonPriceFont", "C0", "sliderValueFont", "D0", "stepInputDescriptionFont", "E0", "stepInputLabelFont", "F0", "stepInputValueFont", "G0", "switchDescriptionFont", "H0", "switchLabelFont", "I0", "tableCellStandardFont", "J0", "tabsItemLabelFont", "K0", "toastContentFont", "L0", "toolbarActionLabelFont", "M0", "toolbarSubtitleFont", "N0", "toolbarTitleFont", "O0", "typeaheadInputFont", "P0", "typeaheadListItemFont", "Q0", "typeaheadListItemSubtextFont", "R0", "typeaheadListTitleFont", "egds-tokens-android-travelocity_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tf3.f */
/* loaded from: classes6.dex */
public final class C72522f {

    /* renamed from: a */
    @NotNull
    public static final C72522f f292892a = new C72522f();

    /* renamed from: b */
    public static final int f292893b = 0;

    @JvmName
    @NotNull
    /* renamed from: A */
    public final TextStyle m228440A(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1120531320);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1120531320, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-dialogHeadingFont> (EGDSFontStyles.kt:1408)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(24, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: A0 */
    public final TextStyle m228441A0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1638023296);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1638023296, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-radioButtonLabelFont> (EGDSFontStyles.kt:4743)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: B */
    public final TextStyle m228442B(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1270628832);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1270628832, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-dialogParagraphFont> (EGDSFontStyles.kt:1437)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: B0 */
    public final TextStyle m228443B0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1084198880);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1084198880, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-radioButtonPriceFont> (EGDSFontStyles.kt:4772)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: C */
    public final TextStyle m228444C(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(307426748);
        if (C3049b.m12463J()) {
            C3049b.m12472S(307426748, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-font100Bold> (EGDSFontStyles.kt:1640)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(10, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: C0 */
    public final TextStyle m228445C0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(944542348);
        if (C3049b.m12463J()) {
            C3049b.m12472S(944542348, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-sliderValueFont> (EGDSFontStyles.kt:4888)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: D */
    public final TextStyle m228446D(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-252808640);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-252808640, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-font100Regular> (EGDSFontStyles.kt:1698)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(10, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: D0 */
    public final TextStyle m228447D0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-108981088);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-108981088, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-stepInputDescriptionFont> (EGDSFontStyles.kt:5497)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: E */
    public final TextStyle m228448E(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-798460294);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-798460294, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-font200Bold> (EGDSFontStyles.kt:1727)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: E0 */
    public final TextStyle m228449E0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(621050144);
        if (C3049b.m12463J()) {
            C3049b.m12472S(621050144, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-stepInputLabelFont> (EGDSFontStyles.kt:5526)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: F */
    public final TextStyle m228450F(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-284520358);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-284520358, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-font200Medium> (EGDSFontStyles.kt:1785)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: F0 */
    public final TextStyle m228451F0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1424721856);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1424721856, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-stepInputValueFont> (EGDSFontStyles.kt:5555)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: G */
    public final TextStyle m228452G(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1571151200);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1571151200, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-font200Regular> (EGDSFontStyles.kt:1843)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: G0 */
    public final TextStyle m228453G0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-620739492);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-620739492, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-switchDescriptionFont> (EGDSFontStyles.kt:5584)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: H */
    public final TextStyle m228454H(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1904347336);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1904347336, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-font300Bold> (EGDSFontStyles.kt:1930)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: H0 */
    public final TextStyle m228455H0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-259880852);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-259880852, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-switchLabelFont> (EGDSFontStyles.kt:5613)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: I */
    public final TextStyle m228456I(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(731824352);
        if (C3049b.m12463J()) {
            C3049b.m12472S(731824352, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-font300BoldUnderline> (EGDSFontStyles.kt:1959)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99541d(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: I0 */
    public final TextStyle m228457I0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1220729390);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1220729390, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-tableCellStandardFont> (EGDSFontStyles.kt:5671)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: J */
    public final TextStyle m228458J(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1810125352);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1810125352, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-font300Medium> (EGDSFontStyles.kt:1988)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: J0 */
    public final TextStyle m228459J0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1617570854);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1617570854, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-tabsItemLabelFont> (EGDSFontStyles.kt:5700)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: K */
    public final TextStyle m228460K(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1405473536);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1405473536, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-font300Regular> (EGDSFontStyles.kt:2046)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: K0 */
    public final TextStyle m228461K0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1947612640);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1947612640, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-toastContentFont> (EGDSFontStyles.kt:5729)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: L */
    public final TextStyle m228462L(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-673961374);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-673961374, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-font300RegularUnderline> (EGDSFontStyles.kt:2104)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99541d(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: L0 */
    public final TextStyle m228463L0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(294222400);
        if (C3049b.m12463J()) {
            C3049b.m12472S(294222400, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-toolbarActionLabelFont> (EGDSFontStyles.kt:5758)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: M */
    public final TextStyle m228464M(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1284732918);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1284732918, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-font400Bold> (EGDSFontStyles.kt:2133)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: M0 */
    public final TextStyle m228465M0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-67021050);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-67021050, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-toolbarSubtitleFont> (EGDSFontStyles.kt:5787)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: N */
    public final TextStyle m228466N(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1628833280);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1628833280, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-font400BoldUnderline> (EGDSFontStyles.kt:2162)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99541d(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: N0 */
    public final TextStyle m228467N0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-2074500288);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2074500288, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-toolbarTitleFont> (EGDSFontStyles.kt:5816)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: O */
    public final TextStyle m228468O(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(959236950);
        if (C3049b.m12463J()) {
            C3049b.m12472S(959236950, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-font400Medium> (EGDSFontStyles.kt:2191)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: O0 */
    public final TextStyle m228469O0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1009215936);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1009215936, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-typeaheadInputFont> (EGDSFontStyles.kt:5845)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(32, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(28, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: P */
    public final TextStyle m228470P(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(87130976);
        if (C3049b.m12463J()) {
            C3049b.m12472S(87130976, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-font400Regular> (EGDSFontStyles.kt:2249)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: P0 */
    public final TextStyle m228471P0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(700015420);
        if (C3049b.m12463J()) {
            C3049b.m12472S(700015420, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-typeaheadListItemFont> (EGDSFontStyles.kt:5874)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: Q */
    public final TextStyle m228472Q(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1150461856);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1150461856, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-font400RegularUnderline> (EGDSFontStyles.kt:2307)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99541d(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: Q0 */
    public final TextStyle m228473Q0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1203249856);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1203249856, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-typeaheadListItemSubtextFont> (EGDSFontStyles.kt:5903)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: R */
    public final TextStyle m228474R(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-848215730);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-848215730, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-font800Medium> (EGDSFontStyles.kt:2626)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(44, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(42, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: R0 */
    public final TextStyle m228475R0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(140361792);
        if (C3049b.m12463J()) {
            C3049b.m12472S(140361792, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-typeaheadListTitleFont> (EGDSFontStyles.kt:5932)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: S */
    public final TextStyle m228476S(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1948506464);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1948506464, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-groupedFieldLabelRequiredIndicatorFont> (EGDSFontStyles.kt:2945)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: T */
    public final TextStyle m228477T(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1983870170);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1983870170, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-inputErrorMsgFont> (EGDSFontStyles.kt:2974)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: U */
    public final TextStyle m228478U(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1207076890);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1207076890, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-inputFloatedLabelFont> (EGDSFontStyles.kt:3003)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: V */
    public final TextStyle m228479V(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1445136882);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1445136882, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-inputInstructionsFont> (EGDSFontStyles.kt:3061)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: W */
    public final TextStyle m228480W(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(41289376);
        if (C3049b.m12463J()) {
            C3049b.m12472S(41289376, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-inputLabelFont> (EGDSFontStyles.kt:3090)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: X */
    public final TextStyle m228481X(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(810373440);
        if (C3049b.m12463J()) {
            C3049b.m12472S(810373440, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-inputPlaceholderFont> (EGDSFontStyles.kt:3148)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: Y */
    public final TextStyle m228482Y(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1201822656);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1201822656, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-inputValueFont> (EGDSFontStyles.kt:3177)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: Z */
    public final TextStyle m228483Z(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1660927616);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1660927616, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-linkInlineLargeDefaultFont> (EGDSFontStyles.kt:3351)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99541d(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    /* renamed from: a */
    public final float m228484a(double d14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-270962430);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-270962430, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.applyDimension (EGDSFontStyles.kt:23)");
        }
        float fApplyDimension = TypedValue.applyDimension(0, (float) d14, ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getDisplayMetrics());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return fApplyDimension;
    }

    @JvmName
    @NotNull
    /* renamed from: a0 */
    public final TextStyle m228485a0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1186394182);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1186394182, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-linkInlineMediumDefaultFont> (EGDSFontStyles.kt:3438)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99541d(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    /* renamed from: b */
    public final float m228486b(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        interfaceC3048a.mo12197N(-534937816);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-534937816, i15, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.applyDimension (EGDSFontStyles.kt:17)");
        }
        float fApplyDimension = TypedValue.applyDimension(2, i14, ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getDisplayMetrics());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return fApplyDimension;
    }

    @JvmName
    @NotNull
    /* renamed from: b0 */
    public final TextStyle m228487b0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(445161472);
        if (C3049b.m12463J()) {
            C3049b.m12472S(445161472, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-linkInlineSmallDefaultFont> (EGDSFontStyles.kt:3525)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99541d(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: c */
    public final TextStyle m228488c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(2103437024);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2103437024, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-avatarExtraLargeFont> (EGDSFontStyles.kt:45)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(24, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: c0 */
    public final TextStyle m228489c0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-813547680);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-813547680, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-linkLargeDefaultFont> (EGDSFontStyles.kt:3699)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: d */
    public final TextStyle m228490d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(791336808);
        if (C3049b.m12463J()) {
            C3049b.m12472S(791336808, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-avatarLargeFont> (EGDSFontStyles.kt:74)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: d0 */
    public final TextStyle m228491d0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(197719368);
        if (C3049b.m12463J()) {
            C3049b.m12472S(197719368, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-linkMediumDefaultFont> (EGDSFontStyles.kt:3786)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: e */
    public final TextStyle m228492e(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1800945504);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1800945504, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-avatarMediumFont> (EGDSFontStyles.kt:103)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: e0 */
    public final TextStyle m228493e0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(888943840);
        if (C3049b.m12463J()) {
            C3049b.m12472S(888943840, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-linkSmallDefaultFont> (EGDSFontStyles.kt:3873)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: f */
    public final TextStyle m228494f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-421020464);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-421020464, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-avatarSmallFont> (EGDSFontStyles.kt:132)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: f0 */
    public final TextStyle m228495f0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-880896506);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-880896506, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-list1Font> (EGDSFontStyles.kt:3931)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: g */
    public final TextStyle m228496g(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-593290912);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-593290912, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-badgeLargeFont> (EGDSFontStyles.kt:161)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: g0 */
    public final TextStyle m228497g0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(138160644);
        if (C3049b.m12463J()) {
            C3049b.m12472S(138160644, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-list2Font> (EGDSFontStyles.kt:3960)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: h */
    public final TextStyle m228498h(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1265096320);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1265096320, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-badgeNotificationCountFont> (EGDSFontStyles.kt:190)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(10, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: h0 */
    public final TextStyle m228499h0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1157217794);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1157217794, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-list3Font> (EGDSFontStyles.kt:3989)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: i */
    public final TextStyle m228500i(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1773183776);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1773183776, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-badgeSmallFont> (EGDSFontStyles.kt:219)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(10, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: i0 */
    public final TextStyle m228501i0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-82078410);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-82078410, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-mapPinLabelFont> (EGDSFontStyles.kt:4047)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: j */
    public final TextStyle m228502j(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1015179700);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1015179700, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-bannerDescriptionFont> (EGDSFontStyles.kt:248)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: j0 */
    public final TextStyle m228503j0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(870629200);
        if (C3049b.m12463J()) {
            C3049b.m12472S(870629200, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-mapPinPlaceFont> (EGDSFontStyles.kt:4076)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: k */
    public final TextStyle m228504k(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(683562048);
        if (C3049b.m12463J()) {
            C3049b.m12472S(683562048, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-bannerHeadingFont> (EGDSFontStyles.kt:277)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: k0 */
    public final TextStyle m228505k0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1301478242);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1301478242, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-mapPinProductFocalLabelFont> (EGDSFontStyles.kt:4105)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: l */
    public final TextStyle m228506l(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-2053295882);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2053295882, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-bannerLinkDefaultFont> (EGDSFontStyles.kt:335)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99541d(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: l0 */
    public final TextStyle m228507l0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1043477696);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1043477696, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-mapPinProductFocalSubLabelFont> (EGDSFontStyles.kt:4134)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: m */
    public final TextStyle m228508m(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-222556494);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-222556494, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-buttonToggleInlineRegularFont> (EGDSFontStyles.kt:625)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: m0 */
    public final TextStyle m228509m0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1428106880);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1428106880, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-mapPinProductFont> (EGDSFontStyles.kt:4163)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: n */
    public final TextStyle m228510n(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(72673184);
        if (C3049b.m12463J()) {
            C3049b.m12472S(72673184, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-buttonToggleStackedBoldFont> (EGDSFontStyles.kt:654)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(10, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: n0 */
    public final TextStyle m228511n0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1284242272);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1284242272, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-menuListItemFont> (EGDSFontStyles.kt:4192)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: o */
    public final TextStyle m228512o(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-25599424);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-25599424, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-buttonToggleStackedRegularFont> (EGDSFontStyles.kt:683)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(10, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: o0 */
    public final TextStyle m228513o0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(476206134);
        if (C3049b.m12463J()) {
            C3049b.m12472S(476206134, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-menuListTitleFont> (EGDSFontStyles.kt:4221)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: p */
    public final TextStyle m228514p(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-305960686);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-305960686, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-calendarMonthNameFont> (EGDSFontStyles.kt:741)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: p0 */
    public final TextStyle m228515p0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(823370560);
        if (C3049b.m12463J()) {
            C3049b.m12472S(823370560, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-moreInfoTriggerLargeBoldDefaultFont> (EGDSFontStyles.kt:4250)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: q */
    public final TextStyle m228516q(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(569283392);
        if (C3049b.m12463J()) {
            C3049b.m12472S(569283392, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-cardFeaturedHeaderFont> (EGDSFontStyles.kt:770)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: q0 */
    public final TextStyle m228517q0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(357461312);
        if (C3049b.m12463J()) {
            C3049b.m12472S(357461312, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-moreInfoTriggerLargeRegularDefaultFont> (EGDSFontStyles.kt:4308)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: r */
    public final TextStyle m228518r(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(909120506);
        if (C3049b.m12463J()) {
            C3049b.m12472S(909120506, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-checkboxDescriptionFont> (EGDSFontStyles.kt:799)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: r0 */
    public final TextStyle m228519r0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(550407968);
        if (C3049b.m12463J()) {
            C3049b.m12472S(550407968, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-moreInfoTriggerMediumBoldDefaultFont> (EGDSFontStyles.kt:4366)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: s */
    public final TextStyle m228520s(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1528256094);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1528256094, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-checkboxErrorFont> (EGDSFontStyles.kt:828)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: s0 */
    public final TextStyle m228521s0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1899759822);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1899759822, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-moreInfoTriggerMediumRegularDefaultFont> (EGDSFontStyles.kt:4424)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: t */
    public final TextStyle m228522t(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1195043786);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1195043786, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-checkboxLabelFont> (EGDSFontStyles.kt:857)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: t0 */
    public final TextStyle m228523t0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1722945832);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1722945832, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-moreInfoTriggerSmallBoldDefaultFont> (EGDSFontStyles.kt:4482)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: u */
    public final TextStyle m228524u(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1379358528);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1379358528, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-checkboxLabelRequiredIndicatorFont> (EGDSFontStyles.kt:886)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: u0 */
    public final TextStyle m228525u0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1448733888);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1448733888, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-moreInfoTriggerSmallRegularDefaultFont> (EGDSFontStyles.kt:4540)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: v */
    public final TextStyle m228526v(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(926969888);
        if (C3049b.m12463J()) {
            C3049b.m12472S(926969888, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-checkboxPriceFont> (EGDSFontStyles.kt:915)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: v0 */
    public final TextStyle m228527v0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-562049098);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-562049098, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-pillLabelFont> (EGDSFontStyles.kt:4598)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: w */
    public final TextStyle m228528w(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-446759758);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-446759758, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-dateRangeDateFont> (EGDSFontStyles.kt:1176)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: w0 */
    public final TextStyle m228529w0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(20350880);
        if (C3049b.m12463J()) {
            C3049b.m12472S(20350880, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-progressBarLabelFont> (EGDSFontStyles.kt:4627)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: x */
    public final TextStyle m228530x(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(102269568);
        if (C3049b.m12463J()) {
            C3049b.m12472S(102269568, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-dateRangePositivePriceFont> (EGDSFontStyles.kt:1205)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: x0 */
    public final TextStyle m228531x0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1981262592);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1981262592, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-progressBarValueFont> (EGDSFontStyles.kt:4656)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: y */
    public final TextStyle m228532y(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-938382944);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-938382944, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-dateRangePriceFont> (EGDSFontStyles.kt:1234)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(18, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(14, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: y0 */
    public final TextStyle m228533y0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-851302336);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-851302336, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-radioButtonDescriptionFont> (EGDSFontStyles.kt:4685)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: z */
    public final TextStyle m228534z(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-956784544);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-956784544, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-dateSelectorPlaybackFont> (EGDSFontStyles.kt:1379)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(700);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(24, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(20, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: z0 */
    public final TextStyle m228535z0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1962805504);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1962805504, i14, -1, "com.expediagroup.egds.tokens.EGDSFontStyles.<get-radioButtonErrorFont> (EGDSFontStyles.kt:4714)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        FontWeight fontWeight = new FontWeight(400);
        C72522f c72522f = f292892a;
        long jMo6762q = interfaceC42755d.mo6762q(c72522f.m228486b(16, interfaceC3048a, 54));
        long j14 = 0;
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        TextStyle textStyle = new TextStyle(j14, interfaceC42755d.mo6762q(c72522f.m228486b(12, interfaceC3048a, 54)), fontWeight, c7423y, c7424z, C18520e.m48527a(), str, interfaceC42755d.mo6762q(c72522f.m228484a(MapConstants.DEFAULT_COORDINATE, interfaceC3048a, 54)), c33510a, textGeometricTransform, localeList, j15, C33520k.INSTANCE.m99540c(), (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, jMo6762q, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16117593, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }
}
