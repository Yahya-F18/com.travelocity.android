package com.expediagroup.egds.tokens;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p607t1.C71326e;

/* compiled from: EGDSIcons.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b`\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\r\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u0011\u0010\u000f\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u0011\u0010\u0011\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0006R\u0011\u0010\u0013\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0006R\u0011\u0010\u0015\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0006R\u0011\u0010\u0017\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0006R\u0011\u0010\u0019\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0006R\u0011\u0010\u001b\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0006R\u0011\u0010\u001d\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0006R\u0011\u0010\u001f\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0006R\u0011\u0010!\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b \u0010\u0006R\u0011\u0010#\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\"\u0010\u0006R\u0011\u0010%\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b$\u0010\u0006R\u0011\u0010'\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b&\u0010\u0006R\u0011\u0010)\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b(\u0010\u0006R\u0011\u0010+\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b*\u0010\u0006R\u0011\u0010-\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b,\u0010\u0006R\u0011\u0010/\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b.\u0010\u0006R\u0011\u00101\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b0\u0010\u0006R\u0011\u00103\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b2\u0010\u0006R\u0011\u00105\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b4\u0010\u0006R\u0011\u00107\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b6\u0010\u0006R\u0011\u00109\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b8\u0010\u0006R\u0011\u0010;\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b:\u0010\u0006R\u0011\u0010=\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b<\u0010\u0006R\u0011\u0010?\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b>\u0010\u0006R\u0011\u0010A\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b@\u0010\u0006R\u0011\u0010C\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\bB\u0010\u0006R\u0011\u0010E\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\bD\u0010\u0006R\u0011\u0010G\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\bF\u0010\u0006R\u0011\u0010I\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\bH\u0010\u0006R\u0011\u0010K\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\bJ\u0010\u0006R\u0011\u0010M\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\bL\u0010\u0006R\u0011\u0010O\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\bN\u0010\u0006R\u0011\u0010Q\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\bP\u0010\u0006R\u0011\u0010S\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\bR\u0010\u0006R\u0011\u0010U\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\bT\u0010\u0006R\u0011\u0010W\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\bV\u0010\u0006R\u0011\u0010Y\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\bX\u0010\u0006R\u0011\u0010[\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\bZ\u0010\u0006R\u0011\u0010]\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\\\u0010\u0006R\u0011\u0010_\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b^\u0010\u0006R\u0011\u0010a\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b`\u0010\u0006R\u0011\u0010c\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\bb\u0010\u0006¨\u0006d"}, m122960d2 = {"Lcom/expediagroup/egds/tokens/g;", "", "<init>", "()V", "Lh1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Lh1/c;", "iconAccessibility", "b", "iconAdd", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "iconAddCard", "d", "iconArrowBack", "e", "iconArrowDownward", PhoneLaunchActivity.TAG, "iconArrowForward", "g", "iconArrowUpward", "h", "iconAssistant", "i", "iconAttachFile", "j", "iconBrightness1", "k", "iconBrightness1Half", "l", "iconCameraAlt", "m", "iconCheck", "n", "iconCheckCircle", "o", "iconChevronRight", "p", "iconClear", "q", "iconClose", "r", "iconComment", "s", "iconCopyContent", "t", "iconDirectionsCar", "u", "iconDirectionsWalk", Defaults.ABLY_VERSION_PARAM, "iconDocument", "w", "iconExpandLess", "x", "iconExpandMore", "y", "iconFavorite", "z", "iconFavoriteBorder", "A", "iconInfoOutline", "B", "iconMoreHoriz", "C", "iconMoreVert", "D", "iconMyLocation", "E", "iconNavigateNext", "F", "iconNotifications", "G", "iconNotificationsNone", "H", "iconPause", "I", "iconPhotoLibrary", "J", "iconPlayArrow", "K", "iconRemove", "L", "iconSearch", "M", "iconStar", "N", "iconStarHalf", "O", "iconSubdirectoryArrowRight", "P", "iconSwapHoriz", "Q", "iconSwapVert", "R", "iconVolumeOff", "S", "iconVolumeUp", "T", "iconWarning", "U", "iconWifi", "egds-tokens-android-travelocity_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: com.expediagroup.egds.tokens.g */
/* loaded from: classes6.dex */
public final class C18522g {

    /* renamed from: a */
    @NotNull
    public static final C18522g f60324a = new C18522g();

    /* renamed from: b */
    public static final int f60325b = 0;

    @JvmName
    @NotNull
    /* renamed from: A */
    public final AbstractC31158c m48532A(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1107810337);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1107810337, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconInfoOutline> (EGDSIcons.kt:782)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__info_outline, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: B */
    public final AbstractC31158c m48533B(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-171436869);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-171436869, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconMoreHoriz> (EGDSIcons.kt:1038)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__more_horiz, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: C */
    public final AbstractC31158c m48534C(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(2071006811);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2071006811, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconMoreVert> (EGDSIcons.kt:1042)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__more_vert, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: D */
    public final AbstractC31158c m48535D(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(2049604667);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2049604667, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconMyLocation> (EGDSIcons.kt:1054)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__my_location, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: E */
    public final AbstractC31158c m48536E(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1649740389);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1649740389, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconNavigateNext> (EGDSIcons.kt:1066)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__navigate_next, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: F */
    public final AbstractC31158c m48537F(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(12739321);
        if (C3049b.m12463J()) {
            C3049b.m12472S(12739321, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconNotifications> (EGDSIcons.kt:1074)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__notifications, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: G */
    public final AbstractC31158c m48538G(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-2109546295);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2109546295, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconNotificationsNone> (EGDSIcons.kt:1082)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__notifications_none, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: H */
    public final AbstractC31158c m48539H(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(501921629);
        if (C3049b.m12463J()) {
            C3049b.m12472S(501921629, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconPause> (EGDSIcons.kt:1118)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__pause, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: I */
    public final AbstractC31158c m48540I(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-499432517);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-499432517, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconPhotoLibrary> (EGDSIcons.kt:1166)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__photo_library, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: J */
    public final AbstractC31158c m48541J(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-17171041);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-17171041, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconPlayArrow> (EGDSIcons.kt:1178)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__play_arrow, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: K */
    public final AbstractC31158c m48542K(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(284377179);
        if (C3049b.m12463J()) {
            C3049b.m12472S(284377179, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconRemove> (EGDSIcons.kt:1254)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__remove, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: L */
    public final AbstractC31158c m48543L(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(224849371);
        if (C3049b.m12463J()) {
            C3049b.m12472S(224849371, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconSearch> (EGDSIcons.kt:1310)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__search, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: M */
    public final AbstractC31158c m48544M(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1016907611);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1016907611, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconStar> (EGDSIcons.kt:1446)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__star, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: N */
    public final AbstractC31158c m48545N(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(161598011);
        if (C3049b.m12463J()) {
            C3049b.m12472S(161598011, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconStarHalf> (EGDSIcons.kt:1450)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__star_half, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: O */
    public final AbstractC31158c m48546O(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-890748709);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-890748709, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconSubdirectoryArrowRight> (EGDSIcons.kt:1458)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__subdirectory_arrow_right, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: P */
    public final AbstractC31158c m48547P(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1860513079);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1860513079, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconSwapHoriz> (EGDSIcons.kt:1462)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__swap_horiz, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: Q */
    public final AbstractC31158c m48548Q(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1194684901);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1194684901, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconSwapVert> (EGDSIcons.kt:1466)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__swap_vert, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: R */
    public final AbstractC31158c m48549R(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1379024927);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1379024927, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconVolumeOff> (EGDSIcons.kt:1610)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__volume_off, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: S */
    public final AbstractC31158c m48550S(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(475250747);
        if (C3049b.m12463J()) {
            C3049b.m12472S(475250747, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconVolumeUp> (EGDSIcons.kt:1614)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__volume_up, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: T */
    public final AbstractC31158c m48551T(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1966220335);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1966220335, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconWarning> (EGDSIcons.kt:1626)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__warning, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: U */
    public final AbstractC31158c m48552U(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1773144773);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1773144773, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconWifi> (EGDSIcons.kt:1822)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__wifi, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: a */
    public final AbstractC31158c m48553a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1957969491);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1957969491, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconAccessibility> (EGDSIcons.kt:22)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__accessibility, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: b */
    public final AbstractC31158c m48554b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1544027463);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1544027463, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconAdd> (EGDSIcons.kt:34)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__add, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: c */
    public final AbstractC31158c m48555c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(755015399);
        if (C3049b.m12463J()) {
            C3049b.m12472S(755015399, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconAddCard> (EGDSIcons.kt:42)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__add_card, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: d */
    public final AbstractC31158c m48556d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-743798999);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-743798999, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconArrowBack> (EGDSIcons.kt:102)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__arrow_back, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: e */
    public final AbstractC31158c m48557e(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1679727365);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1679727365, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconArrowDownward> (EGDSIcons.kt:106)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__arrow_downward, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: f */
    public final AbstractC31158c m48558f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1342232421);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1342232421, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconArrowForward> (EGDSIcons.kt:118)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__arrow_forward, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: g */
    public final AbstractC31158c m48559g(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-124356215);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-124356215, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconArrowUpward> (EGDSIcons.kt:122)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__arrow_upward, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: h */
    public final AbstractC31158c m48560h(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(410789133);
        if (C3049b.m12463J()) {
            C3049b.m12472S(410789133, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconAssistant> (EGDSIcons.kt:134)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__assistant, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: i */
    public final AbstractC31158c m48561i(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1098940475);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1098940475, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconAttachFile> (EGDSIcons.kt:138)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__attach_file, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: j */
    public final AbstractC31158c m48562j(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1730977911);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1730977911, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconBrightness1> (EGDSIcons.kt:234)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__brightness_1, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: k */
    public final AbstractC31158c m48563k(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1000761827);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1000761827, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconBrightness1Half> (EGDSIcons.kt:238)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__brightness_1_half, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: l */
    public final AbstractC31158c m48564l(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1664458433);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1664458433, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconCameraAlt> (EGDSIcons.kt:278)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__camera_alt, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: m */
    public final AbstractC31158c m48565m(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(173721017);
        if (C3049b.m12463J()) {
            C3049b.m12472S(173721017, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconCheck> (EGDSIcons.kt:322)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__check, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: n */
    public final AbstractC31158c m48566n(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1869857689);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1869857689, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconCheckCircle> (EGDSIcons.kt:326)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__check_circle, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: o */
    public final AbstractC31158c m48567o(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(170686139);
        if (C3049b.m12463J()) {
            C3049b.m12472S(170686139, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconChevronRight> (EGDSIcons.kt:354)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__chevron_right, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: p */
    public final AbstractC31158c m48568p(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(980371567);
        if (C3049b.m12463J()) {
            C3049b.m12472S(980371567, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconClear> (EGDSIcons.kt:386)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__clear, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: q */
    public final AbstractC31158c m48569q(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(897372121);
        if (C3049b.m12463J()) {
            C3049b.m12472S(897372121, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconClose> (EGDSIcons.kt:390)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__close, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: r */
    public final AbstractC31158c m48570r(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1743427531);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1743427531, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconComment> (EGDSIcons.kt:414)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__comment, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: s */
    public final AbstractC31158c m48571s(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1604608257);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1604608257, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconCopyContent> (EGDSIcons.kt:438)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__copy_content, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: t */
    public final AbstractC31158c m48572t(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(591840777);
        if (C3049b.m12463J()) {
            C3049b.m12472S(591840777, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconDirectionsCar> (EGDSIcons.kt:506)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__directions_car, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: u */
    public final AbstractC31158c m48573u(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-820059205);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-820059205, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconDirectionsWalk> (EGDSIcons.kt:514)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__directions_walk, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: v */
    public final AbstractC31158c m48574v(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-675827461);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-675827461, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconDocument> (EGDSIcons.kt:530)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__document, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: w */
    public final AbstractC31158c m48575w(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-194948613);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-194948613, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconExpandLess> (EGDSIcons.kt:586)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__expand_less, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: x */
    public final AbstractC31158c m48576x(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1251542405);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1251542405, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconExpandMore> (EGDSIcons.kt:590)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__expand_more, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: y */
    public final AbstractC31158c m48577y(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1375270171);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1375270171, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconFavorite> (EGDSIcons.kt:610)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__favorite, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }

    @JvmName
    @NotNull
    /* renamed from: z */
    public final AbstractC31158c m48578z(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1265412315);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1265412315, i14, -1, "com.expediagroup.egds.tokens.EGDSIcons.<get-iconFavoriteBorder> (EGDSIcons.kt:614)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__favorite_border, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM223049c;
    }
}
