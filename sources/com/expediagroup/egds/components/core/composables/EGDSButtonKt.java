package com.expediagroup.egds.components.core.composables;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3079g;
import androidx.compose.p019ui.draw.C3083k;
import androidx.compose.p019ui.graphics.C3182i0;
import androidx.compose.p019ui.graphics.C3183i1;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18521f;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import db3.C21573d;
import db3.C21585p;
import db3.EGDSColorTheme;
import io.ably.lib.transport.Defaults;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jb3.C36377f;
import kotlin.AbstractC7402n;
import kotlin.C53512x1;
import kotlin.FontWeight;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ob3.C57259a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p165d1.C21067m;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26242d;
import p307i2.C33519j;
import p307i2.C33529t;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.C42774w;
import p607t1.C71326e;
import p607t1.C71327f;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.TextStyle;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EGDSButtonDimens;
import xb3.EGDSButtonIconDimens;
import xb3.EGDSButtonLabelDimens;
import xb3.EGDSButtonSpacing;
import xb3.EGDSButtonSpacingDimens;

/* compiled from: EGDSButton.kt */
@Metadata(m122959d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a9\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001ay\u0010\u0016\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0085\u0001\u0010\u0019\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u008f\u0001\u0010\u001c\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\u001b\u001a\u00020\u00122\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a}\u0010\u001e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00122\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000fH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u008d\u0001\u0010#\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010 \u001a\u00020\u00122\b\b\u0002\u0010!\u001a\u00020\u00122\b\b\u0002\u0010\"\u001a\u00020\u00122\b\b\u0002\u0010\u001b\u001a\u00020\u00122\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000fH\u0003¢\u0006\u0004\b#\u0010$\u001a\u0086\u0001\u0010+\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020%2\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00122\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000fH\u0003ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a|\u0010-\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010(\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00122\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)2\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001a\u001b\u00101\u001a\u00020\u0005*\u00020\u00052\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102\u001a%\u00105\u001a\u00020\u0005*\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106\u001a,\u0010>\u001a\u00020=*\u0002072\f\u0010:\u001a\b\u0012\u0004\u0012\u000209082\u0006\u0010<\u001a\u00020;H\u0002ø\u0001\u0000¢\u0006\u0004\b>\u0010?\u001a,\u0010B\u001a\u00020\u00032\u0006\u0010A\u001a\u00020@2\u0006\u00104\u001a\u0002032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0003ø\u0001\u0000¢\u0006\u0004\bB\u0010C\u001a:\u0010G\u001a\u00020\u0003*\u00020D2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010'\u001a\u00020%2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000fH\u0003ø\u0001\u0000¢\u0006\u0004\bG\u0010H\u001a*\u0010J\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010I\u001a\u00020%H\u0003ø\u0001\u0000¢\u0006\u0004\bJ\u0010K\u001a\u001b\u0010O\u001a\u00020N2\n\b\u0001\u0010M\u001a\u0004\u0018\u00010LH\u0003¢\u0006\u0004\bO\u0010P\u001a\u0013\u0010R\u001a\u00020Q*\u00020\u000bH\u0003¢\u0006\u0004\bR\u0010S\u001a\u0013\u0010T\u001a\u00020@*\u00020\u000bH\u0003¢\u0006\u0004\bT\u0010U\u001a\u0013\u0010V\u001a\u00020Q*\u00020\u000bH\u0003¢\u0006\u0004\bV\u0010S\u001a\u001f\u0010X\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020@0W*\u00020/H\u0003¢\u0006\u0004\bX\u0010Y\u001a\u0013\u0010Z\u001a\u00020@*\u00020/H\u0003¢\u0006\u0004\bZ\u0010[\u001a\u001b\u0010^\u001a\u00020Q*\u00020\r2\u0006\u0010]\u001a\u00020\\H\u0003¢\u0006\u0004\b^\u0010_\u001a!\u0010b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020a\u0012\u0004\u0012\u00020%0W0`H\u0003¢\u0006\u0004\bb\u0010c\u001a\u0015\u0010d\u001a\b\u0012\u0004\u0012\u00020%08H\u0003¢\u0006\u0004\bd\u0010e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006f"}, m122960d2 = {"Lxb3/a;", C20314k.a.f69536h, "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "La0/l;", "interactionSource", PhoneLaunchActivity.TAG, "(Lxb3/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;La0/l;Landroidx/compose/runtime/a;II)V", "Lxb3/k;", "buttonType", "Lxb3/f;", "iconType", "", PillElement.JSON_PROPERTY_LABEL, "onClickLabel", "", "isInverse", "isEnabled", "isActive", "g", "(Lxb3/k;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lxb3/f;Ljava/lang/String;Ljava/lang/String;ZZZLa0/l;Landroidx/compose/runtime/a;II)V", "contentDescription", "h", "(Lxb3/k;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lxb3/f;Ljava/lang/String;Ljava/lang/String;ZZZLa0/l;Ljava/lang/String;Landroidx/compose/runtime/a;III)V", "animateContentSize", "i", "(Lxb3/k;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lxb3/f;Ljava/lang/String;Ljava/lang/String;ZZZZLa0/l;Ljava/lang/String;Landroidx/compose/runtime/a;III)V", "j", "(Lxb3/k;Lxb3/f;La0/l;Landroidx/compose/ui/Modifier;Ljava/lang/String;ZZZZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;III)V", "inverse", "enabled", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "b", "(Lxb3/k;Lxb3/f;La0/l;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;ZZZZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "labelColor", OTUXParamsKeys.OT_UX_ICON_COLOR, "Landroidx/compose/foundation/j;", "border", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxb3/k;Ljava/lang/String;Lxb3/f;JJJLandroidx/compose/foundation/j;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;La0/l;Ljava/lang/String;Landroidx/compose/runtime/a;III)V", "k", "(Ljava/lang/String;Lxb3/k;Lxb3/f;JJLa0/l;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/j;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "Lxb3/d;", "buttonDimens", "z", "(Landroidx/compose/ui/Modifier;Lxb3/d;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/graphics/f2;", "shape", "t", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/j;Landroidx/compose/ui/graphics/f2;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "E", "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;", "Ll2/h;", "elevation", "e", "(FLandroidx/compose/ui/graphics/f2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/o1;", "Lxb3/g;", "labelDimens", "d", "(Landroidx/compose/foundation/layout/o1;Ljava/lang/String;Lxb3/g;JLjava/lang/String;Landroidx/compose/runtime/a;I)V", "tint", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lxb3/k;Lxb3/f;JLandroidx/compose/runtime/a;I)V", "", "cornerRadius", "Landroidx/compose/foundation/shape/d;", "A", "(Ljava/lang/Integer;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/shape/d;", "Landroidx/compose/foundation/layout/f1;", "y", "(Lxb3/k;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "D", "(Lxb3/k;Landroidx/compose/runtime/a;I)F", "w", "Lkotlin/Pair;", "B", "(Lxb3/d;Landroidx/compose/runtime/a;I)Lkotlin/Pair;", Defaults.ABLY_VERSION_PARAM, "(Lxb3/d;Landroidx/compose/runtime/a;I)F", "Lxb3/e;", "dimens", "C", "(Lxb3/f;Lxb3/e;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "", "", "u", "(Landroidx/compose/runtime/a;I)[Lkotlin/Pair;", "x", "(Landroidx/compose/runtime/a;I)Ljava/util/List;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes7.dex */
public final class EGDSButtonKt {

    /* compiled from: EGDSButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$a */
    public static final class C18378a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final C18378a f56006d = new C18378a();

        public C18378a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        }
    }

    /* compiled from: EGDSButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$b */
    public static final class C18379b extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC82436f f56007d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC82441k f56008e;

        /* renamed from: f */
        public final /* synthetic */ long f56009f;

        /* renamed from: g */
        public final /* synthetic */ String f56010g;

        /* renamed from: h */
        public final /* synthetic */ EGDSButtonDimens f56011h;

        /* renamed from: i */
        public final /* synthetic */ long f56012i;

        /* renamed from: j */
        public final /* synthetic */ String f56013j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18379b(AbstractC82436f abstractC82436f, AbstractC82441k abstractC82441k, long j14, String str, EGDSButtonDimens eGDSButtonDimens, long j15, String str2) {
            super(3);
            this.f56007d = abstractC82436f;
            this.f56008e = abstractC82441k;
            this.f56009f = j14;
            this.f56010g = str;
            this.f56011h = eGDSButtonDimens;
            this.f56012i = j15;
            this.f56013j = str2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2035o1 Button, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i14 & 14) == 0) {
                i15 = (interfaceC3048a.mo12268t(Button) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1483791079, i15, -1, "com.expediagroup.egds.components.core.composables.BaseTextButton.<anonymous> (EGDSButton.kt:444)");
            }
            interfaceC3048a.mo12271u(1485080803);
            AbstractC82436f abstractC82436f = this.f56007d;
            if (abstractC82436f instanceof AbstractC82436f.Leading) {
                EGDSButtonKt.m45614c(this.f56008e, abstractC82436f, this.f56009f, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45615d(Button, this.f56010g, this.f56011h.getLabelDimens(), this.f56012i, this.f56013j, interfaceC3048a, i15 & 14);
            AbstractC82436f abstractC82436f2 = this.f56007d;
            if (abstractC82436f2 instanceof AbstractC82436f.Trailing) {
                EGDSButtonKt.m45614c(this.f56008e, abstractC82436f2, this.f56009f, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$c */
    public static final class C18380c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC82441k f56014d;

        /* renamed from: e */
        public final /* synthetic */ String f56015e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC82436f f56016f;

        /* renamed from: g */
        public final /* synthetic */ long f56017g;

        /* renamed from: h */
        public final /* synthetic */ long f56018h;

        /* renamed from: i */
        public final /* synthetic */ long f56019i;

        /* renamed from: j */
        public final /* synthetic */ BorderStroke f56020j;

        /* renamed from: k */
        public final /* synthetic */ boolean f56021k;

        /* renamed from: l */
        public final /* synthetic */ boolean f56022l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f56023m;

        /* renamed from: n */
        public final /* synthetic */ Modifier f56024n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC0016l f56025o;

        /* renamed from: p */
        public final /* synthetic */ String f56026p;

        /* renamed from: q */
        public final /* synthetic */ int f56027q;

        /* renamed from: r */
        public final /* synthetic */ int f56028r;

        /* renamed from: s */
        public final /* synthetic */ int f56029s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18380c(AbstractC82441k abstractC82441k, String str, AbstractC82436f abstractC82436f, long j14, long j15, long j16, BorderStroke borderStroke, boolean z14, boolean z15, Function0<Unit> function0, Modifier modifier, InterfaceC0016l interfaceC0016l, String str2, int i14, int i15, int i16) {
            super(2);
            this.f56014d = abstractC82441k;
            this.f56015e = str;
            this.f56016f = abstractC82436f;
            this.f56017g = j14;
            this.f56018h = j15;
            this.f56019i = j16;
            this.f56020j = borderStroke;
            this.f56021k = z14;
            this.f56022l = z15;
            this.f56023m = function0;
            this.f56024n = modifier;
            this.f56025o = interfaceC0016l;
            this.f56026p = str2;
            this.f56027q = i14;
            this.f56028r = i15;
            this.f56029s = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            EGDSButtonKt.m45612a(this.f56014d, this.f56015e, this.f56016f, this.f56017g, this.f56018h, this.f56019i, this.f56020j, this.f56021k, this.f56022l, this.f56023m, this.f56024n, this.f56025o, this.f56026p, interfaceC3048a, C53512x1.m167679a(this.f56027q | 1), C53512x1.m167679a(this.f56028r), this.f56029s);
        }
    }

    /* compiled from: EGDSButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$d */
    public static final class C18381d extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final C18381d f56030d = new C18381d();

        public C18381d() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$e */
    public static final class C18382e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC82441k f56031d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC82436f f56032e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0016l f56033f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f56034g;

        /* renamed from: h */
        public final /* synthetic */ String f56035h;

        /* renamed from: i */
        public final /* synthetic */ String f56036i;

        /* renamed from: j */
        public final /* synthetic */ boolean f56037j;

        /* renamed from: k */
        public final /* synthetic */ boolean f56038k;

        /* renamed from: l */
        public final /* synthetic */ boolean f56039l;

        /* renamed from: m */
        public final /* synthetic */ boolean f56040m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f56041n;

        /* renamed from: o */
        public final /* synthetic */ String f56042o;

        /* renamed from: p */
        public final /* synthetic */ int f56043p;

        /* renamed from: q */
        public final /* synthetic */ int f56044q;

        /* renamed from: r */
        public final /* synthetic */ int f56045r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18382e(AbstractC82441k abstractC82441k, AbstractC82436f abstractC82436f, InterfaceC0016l interfaceC0016l, Modifier modifier, String str, String str2, boolean z14, boolean z15, boolean z16, boolean z17, Function0<Unit> function0, String str3, int i14, int i15, int i16) {
            super(2);
            this.f56031d = abstractC82441k;
            this.f56032e = abstractC82436f;
            this.f56033f = interfaceC0016l;
            this.f56034g = modifier;
            this.f56035h = str;
            this.f56036i = str2;
            this.f56037j = z14;
            this.f56038k = z15;
            this.f56039l = z16;
            this.f56040m = z17;
            this.f56041n = function0;
            this.f56042o = str3;
            this.f56043p = i14;
            this.f56044q = i15;
            this.f56045r = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            EGDSButtonKt.m45613b(this.f56031d, this.f56032e, this.f56033f, this.f56034g, this.f56035h, this.f56036i, this.f56037j, this.f56038k, this.f56039l, this.f56040m, this.f56041n, this.f56042o, interfaceC3048a, C53512x1.m167679a(this.f56043p | 1), C53512x1.m167679a(this.f56044q), this.f56045r);
        }
    }

    /* compiled from: EGDSButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$f */
    public static final class C18383f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC82441k f56046d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC82436f f56047e;

        /* renamed from: f */
        public final /* synthetic */ long f56048f;

        /* renamed from: g */
        public final /* synthetic */ int f56049g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18383f(AbstractC82441k abstractC82441k, AbstractC82436f abstractC82436f, long j14, int i14) {
            super(2);
            this.f56046d = abstractC82441k;
            this.f56047e = abstractC82436f;
            this.f56048f = j14;
            this.f56049g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            EGDSButtonKt.m45614c(this.f56046d, this.f56047e, this.f56048f, interfaceC3048a, C53512x1.m167679a(this.f56049g | 1));
        }
    }

    /* compiled from: EGDSButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$g */
    public static final class C18384g extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56050d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18384g(String str) {
            super(1);
            this.f56050d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String str = this.f56050d;
            if (str != null) {
                C77035t.m241632d0(semantics, str);
            }
        }
    }

    /* compiled from: EGDSButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$h */
    public static final class C18385h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2035o1 f56051d;

        /* renamed from: e */
        public final /* synthetic */ String f56052e;

        /* renamed from: f */
        public final /* synthetic */ EGDSButtonLabelDimens f56053f;

        /* renamed from: g */
        public final /* synthetic */ long f56054g;

        /* renamed from: h */
        public final /* synthetic */ String f56055h;

        /* renamed from: i */
        public final /* synthetic */ int f56056i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18385h(InterfaceC2035o1 interfaceC2035o1, String str, EGDSButtonLabelDimens eGDSButtonLabelDimens, long j14, String str2, int i14) {
            super(2);
            this.f56051d = interfaceC2035o1;
            this.f56052e = str;
            this.f56053f = eGDSButtonLabelDimens;
            this.f56054g = j14;
            this.f56055h = str2;
            this.f56056i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            EGDSButtonKt.m45615d(this.f56051d, this.f56052e, this.f56053f, this.f56054g, this.f56055h, interfaceC3048a, C53512x1.m167679a(this.f56056i | 1));
        }
    }

    /* compiled from: EGDSButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/draw/g;", "Landroidx/compose/ui/draw/k;", "g", "(Landroidx/compose/ui/draw/g;)Landroidx/compose/ui/draw/k;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$i */
    public static final class C18386i extends Lambda implements Function1<C3079g, C3083k> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3172f2 f56057d;

        /* compiled from: EGDSButton.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$i$a */
        public static final class a extends Lambda implements Function1<InterfaceC26241c, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC3195l1 f56058d;

            /* renamed from: e */
            public final /* synthetic */ C3079g f56059e;

            /* renamed from: f */
            public final /* synthetic */ Ref.ObjectRef<C21067m> f56060f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC3172f2 f56061g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC3195l1 interfaceC3195l1, C3079g c3079g, Ref.ObjectRef<C21067m> objectRef, InterfaceC3172f2 interfaceC3172f2) {
                super(1);
                this.f56058d = interfaceC3195l1;
                this.f56059e = c3079g;
                this.f56060f = objectRef;
                this.f56061g = interfaceC3172f2;
            }

            /* renamed from: a */
            public final void m45642a(@NotNull InterfaceC26241c onDrawWithContent) {
                Intrinsics.checkNotNullParameter(onDrawWithContent, "$this$onDrawWithContent");
                C18386i.m45640h(this.f56059e, this.f56060f, this.f56058d, this.f56061g);
                InterfaceC3195l1 interfaceC3195l1 = this.f56058d;
                int iM13368a = C3182i0.INSTANCE.m13368a();
                InterfaceC26242d drawContext = onDrawWithContent.getDrawContext();
                long jMo77859d = drawContext.mo77859d();
                drawContext.mo77857b().mo13211v();
                try {
                    drawContext.getTransform().mo77870d(interfaceC3195l1, iM13368a);
                    onDrawWithContent.mo77875z0();
                } finally {
                    drawContext.mo77857b().mo13207n();
                    drawContext.mo77860e(jMo77859d);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
                m45642a(interfaceC26241c);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18386i(InterfaceC3172f2 interfaceC3172f2) {
            super(1);
            this.f56057d = interfaceC3172f2;
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [T, d1.m] */
        /* renamed from: h */
        public static final void m45640h(C3079g c3079g, Ref.ObjectRef<C21067m> objectRef, InterfaceC3195l1 interfaceC3195l1, InterfaceC3172f2 interfaceC3172f2) {
            if (C21067m.m61964e(c3079g.m12840d(), objectRef.f160328d)) {
                return;
            }
            interfaceC3195l1.reset();
            C3183i1.m13370a(interfaceC3195l1, interfaceC3172f2.mo8675a(c3079g.m12840d(), c3079g.getLayoutDirection(), c3079g));
            objectRef.f160328d = C21067m.m61962c(c3079g.m12840d());
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C3083k invoke(@NotNull C3079g drawWithCache) {
            Intrinsics.checkNotNullParameter(drawWithCache, "$this$drawWithCache");
            return drawWithCache.m12841r(new a(C3213q.m13537a(), drawWithCache, new Ref.ObjectRef(), this.f56057d));
        }
    }

    /* compiled from: EGDSButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$j */
    public static final class C18387j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f56062d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3172f2 f56063e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f56064f;

        /* renamed from: g */
        public final /* synthetic */ int f56065g;

        /* renamed from: h */
        public final /* synthetic */ int f56066h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18387j(float f14, InterfaceC3172f2 interfaceC3172f2, Modifier modifier, int i14, int i15) {
            super(2);
            this.f56062d = f14;
            this.f56063e = interfaceC3172f2;
            this.f56064f = modifier;
            this.f56065g = i14;
            this.f56066h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            EGDSButtonKt.m45616e(this.f56062d, this.f56063e, this.f56064f, interfaceC3048a, C53512x1.m167679a(this.f56065g | 1), this.f56066h);
        }
    }

    /* compiled from: EGDSButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$k */
    public static final class C18388k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSButtonAttributes f56067d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f56068e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f56069f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0016l f56070g;

        /* renamed from: h */
        public final /* synthetic */ int f56071h;

        /* renamed from: i */
        public final /* synthetic */ int f56072i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18388k(EGDSButtonAttributes eGDSButtonAttributes, Function0<Unit> function0, Modifier modifier, InterfaceC0016l interfaceC0016l, int i14, int i15) {
            super(2);
            this.f56067d = eGDSButtonAttributes;
            this.f56068e = function0;
            this.f56069f = modifier;
            this.f56070g = interfaceC0016l;
            this.f56071h = i14;
            this.f56072i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            EGDSButtonKt.m45617f(this.f56067d, this.f56068e, this.f56069f, this.f56070g, interfaceC3048a, C53512x1.m167679a(this.f56071h | 1), this.f56072i);
        }
    }

    /* compiled from: EGDSButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$l */
    public static final class C18389l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC82441k f56073d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f56074e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f56075f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC82436f f56076g;

        /* renamed from: h */
        public final /* synthetic */ String f56077h;

        /* renamed from: i */
        public final /* synthetic */ String f56078i;

        /* renamed from: j */
        public final /* synthetic */ boolean f56079j;

        /* renamed from: k */
        public final /* synthetic */ boolean f56080k;

        /* renamed from: l */
        public final /* synthetic */ boolean f56081l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC0016l f56082m;

        /* renamed from: n */
        public final /* synthetic */ int f56083n;

        /* renamed from: o */
        public final /* synthetic */ int f56084o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18389l(AbstractC82441k abstractC82441k, Function0<Unit> function0, Modifier modifier, AbstractC82436f abstractC82436f, String str, String str2, boolean z14, boolean z15, boolean z16, InterfaceC0016l interfaceC0016l, int i14, int i15) {
            super(2);
            this.f56073d = abstractC82441k;
            this.f56074e = function0;
            this.f56075f = modifier;
            this.f56076g = abstractC82436f;
            this.f56077h = str;
            this.f56078i = str2;
            this.f56079j = z14;
            this.f56080k = z15;
            this.f56081l = z16;
            this.f56082m = interfaceC0016l;
            this.f56083n = i14;
            this.f56084o = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            EGDSButtonKt.m45618g(this.f56073d, this.f56074e, this.f56075f, this.f56076g, this.f56077h, this.f56078i, this.f56079j, this.f56080k, this.f56081l, this.f56082m, interfaceC3048a, C53512x1.m167679a(this.f56083n | 1), this.f56084o);
        }
    }

    /* compiled from: EGDSButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$m */
    public static final class C18390m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC82441k f56085d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f56086e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f56087f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC82436f f56088g;

        /* renamed from: h */
        public final /* synthetic */ String f56089h;

        /* renamed from: i */
        public final /* synthetic */ String f56090i;

        /* renamed from: j */
        public final /* synthetic */ boolean f56091j;

        /* renamed from: k */
        public final /* synthetic */ boolean f56092k;

        /* renamed from: l */
        public final /* synthetic */ boolean f56093l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC0016l f56094m;

        /* renamed from: n */
        public final /* synthetic */ String f56095n;

        /* renamed from: o */
        public final /* synthetic */ int f56096o;

        /* renamed from: p */
        public final /* synthetic */ int f56097p;

        /* renamed from: q */
        public final /* synthetic */ int f56098q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18390m(AbstractC82441k abstractC82441k, Function0<Unit> function0, Modifier modifier, AbstractC82436f abstractC82436f, String str, String str2, boolean z14, boolean z15, boolean z16, InterfaceC0016l interfaceC0016l, String str3, int i14, int i15, int i16) {
            super(2);
            this.f56085d = abstractC82441k;
            this.f56086e = function0;
            this.f56087f = modifier;
            this.f56088g = abstractC82436f;
            this.f56089h = str;
            this.f56090i = str2;
            this.f56091j = z14;
            this.f56092k = z15;
            this.f56093l = z16;
            this.f56094m = interfaceC0016l;
            this.f56095n = str3;
            this.f56096o = i14;
            this.f56097p = i15;
            this.f56098q = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            EGDSButtonKt.m45619h(this.f56085d, this.f56086e, this.f56087f, this.f56088g, this.f56089h, this.f56090i, this.f56091j, this.f56092k, this.f56093l, this.f56094m, this.f56095n, interfaceC3048a, C53512x1.m167679a(this.f56096o | 1), C53512x1.m167679a(this.f56097p), this.f56098q);
        }
    }

    /* compiled from: EGDSButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$n */
    public static final class C18391n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC82441k f56099d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f56100e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f56101f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC82436f f56102g;

        /* renamed from: h */
        public final /* synthetic */ String f56103h;

        /* renamed from: i */
        public final /* synthetic */ String f56104i;

        /* renamed from: j */
        public final /* synthetic */ boolean f56105j;

        /* renamed from: k */
        public final /* synthetic */ boolean f56106k;

        /* renamed from: l */
        public final /* synthetic */ boolean f56107l;

        /* renamed from: m */
        public final /* synthetic */ boolean f56108m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC0016l f56109n;

        /* renamed from: o */
        public final /* synthetic */ String f56110o;

        /* renamed from: p */
        public final /* synthetic */ int f56111p;

        /* renamed from: q */
        public final /* synthetic */ int f56112q;

        /* renamed from: r */
        public final /* synthetic */ int f56113r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18391n(AbstractC82441k abstractC82441k, Function0<Unit> function0, Modifier modifier, AbstractC82436f abstractC82436f, String str, String str2, boolean z14, boolean z15, boolean z16, boolean z17, InterfaceC0016l interfaceC0016l, String str3, int i14, int i15, int i16) {
            super(2);
            this.f56099d = abstractC82441k;
            this.f56100e = function0;
            this.f56101f = modifier;
            this.f56102g = abstractC82436f;
            this.f56103h = str;
            this.f56104i = str2;
            this.f56105j = z14;
            this.f56106k = z15;
            this.f56107l = z16;
            this.f56108m = z17;
            this.f56109n = interfaceC0016l;
            this.f56110o = str3;
            this.f56111p = i14;
            this.f56112q = i15;
            this.f56113r = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            EGDSButtonKt.m45620i(this.f56099d, this.f56100e, this.f56101f, this.f56102g, this.f56103h, this.f56104i, this.f56105j, this.f56106k, this.f56107l, this.f56108m, this.f56109n, this.f56110o, interfaceC3048a, C53512x1.m167679a(this.f56111p | 1), C53512x1.m167679a(this.f56112q), this.f56113r);
        }
    }

    /* compiled from: EGDSButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$o */
    public static final class C18392o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC82441k f56114d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC82436f f56115e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0016l f56116f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f56117g;

        /* renamed from: h */
        public final /* synthetic */ String f56118h;

        /* renamed from: i */
        public final /* synthetic */ boolean f56119i;

        /* renamed from: j */
        public final /* synthetic */ boolean f56120j;

        /* renamed from: k */
        public final /* synthetic */ boolean f56121k;

        /* renamed from: l */
        public final /* synthetic */ boolean f56122l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f56123m;

        /* renamed from: n */
        public final /* synthetic */ String f56124n;

        /* renamed from: o */
        public final /* synthetic */ int f56125o;

        /* renamed from: p */
        public final /* synthetic */ int f56126p;

        /* renamed from: q */
        public final /* synthetic */ int f56127q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18392o(AbstractC82441k abstractC82441k, AbstractC82436f abstractC82436f, InterfaceC0016l interfaceC0016l, Modifier modifier, String str, boolean z14, boolean z15, boolean z16, boolean z17, Function0<Unit> function0, String str2, int i14, int i15, int i16) {
            super(2);
            this.f56114d = abstractC82441k;
            this.f56115e = abstractC82436f;
            this.f56116f = interfaceC0016l;
            this.f56117g = modifier;
            this.f56118h = str;
            this.f56119i = z14;
            this.f56120j = z15;
            this.f56121k = z16;
            this.f56122l = z17;
            this.f56123m = function0;
            this.f56124n = str2;
            this.f56125o = i14;
            this.f56126p = i15;
            this.f56127q = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            EGDSButtonKt.m45621j(this.f56114d, this.f56115e, this.f56116f, this.f56117g, this.f56118h, this.f56119i, this.f56120j, this.f56121k, this.f56122l, this.f56123m, this.f56124n, interfaceC3048a, C53512x1.m167679a(this.f56125o | 1), C53512x1.m167679a(this.f56126p), this.f56127q);
        }
    }

    /* compiled from: EGDSButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$p */
    public static final class C18393p extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final C18393p f56128d = new C18393p();

        public C18393p() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSButton.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$q */
    public static final class C18394q extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f56129d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18394q(Function0<Unit> function0) {
            super(0);
            this.f56129d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f56129d.invoke();
        }
    }

    /* compiled from: EGDSButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$r */
    public static final class C18395r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56130d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC82441k f56131e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC82436f f56132f;

        /* renamed from: g */
        public final /* synthetic */ long f56133g;

        /* renamed from: h */
        public final /* synthetic */ long f56134h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC0016l f56135i;

        /* renamed from: j */
        public final /* synthetic */ Modifier f56136j;

        /* renamed from: k */
        public final /* synthetic */ boolean f56137k;

        /* renamed from: l */
        public final /* synthetic */ boolean f56138l;

        /* renamed from: m */
        public final /* synthetic */ BorderStroke f56139m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f56140n;

        /* renamed from: o */
        public final /* synthetic */ int f56141o;

        /* renamed from: p */
        public final /* synthetic */ int f56142p;

        /* renamed from: q */
        public final /* synthetic */ int f56143q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18395r(String str, AbstractC82441k abstractC82441k, AbstractC82436f abstractC82436f, long j14, long j15, InterfaceC0016l interfaceC0016l, Modifier modifier, boolean z14, boolean z15, BorderStroke borderStroke, Function0<Unit> function0, int i14, int i15, int i16) {
            super(2);
            this.f56130d = str;
            this.f56131e = abstractC82441k;
            this.f56132f = abstractC82436f;
            this.f56133g = j14;
            this.f56134h = j15;
            this.f56135i = interfaceC0016l;
            this.f56136j = modifier;
            this.f56137k = z14;
            this.f56138l = z15;
            this.f56139m = borderStroke;
            this.f56140n = function0;
            this.f56141o = i14;
            this.f56142p = i15;
            this.f56143q = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            EGDSButtonKt.m45622k(this.f56130d, this.f56131e, this.f56132f, this.f56133g, this.f56134h, this.f56135i, this.f56136j, this.f56137k, this.f56138l, this.f56139m, this.f56140n, interfaceC3048a, C53512x1.m167679a(this.f56141o | 1), C53512x1.m167679a(this.f56142p), this.f56143q);
        }
    }

    /* compiled from: EGDSButton.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$s */
    public static final class C18396s extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ EGDSButtonDimens f56144d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18396s(EGDSButtonDimens eGDSButtonDimens) {
            super(3);
            this.f56144d = eGDSButtonDimens;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m45643a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Modifier modifier;
            Modifier modifierM7591z;
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-1508957766);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1508957766, i14, -1, "com.expediagroup.egds.components.core.composables.enforceTouchTargetSizing.<anonymous> (EGDSButton.kt:546)");
            }
            Integer touchTargetSize = this.f56144d.getTouchTargetSize();
            if (touchTargetSize == null) {
                modifierM7591z = null;
                modifier = composed;
            } else {
                float fM223050a = C71327f.m223050a(touchTargetSize.intValue(), interfaceC3048a, 0);
                modifier = composed;
                modifierM7591z = C2043r1.m7591z(modifier, fM223050a, fM223050a, 0.0f, 0.0f, 12, null);
            }
            Modifier modifier2 = modifierM7591z == null ? modifier : modifierM7591z;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifier2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m45643a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: EGDSButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.EGDSButtonKt$t */
    public static final class C18397t extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f56145d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC3298c1 f56146e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18397t(AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12) {
            super(1);
            this.f56145d = abstractC3298c1;
            this.f56146e = abstractC3298c12;
        }

        /* renamed from: a */
        public final void m45644a(@NotNull AbstractC3298c1.a layout) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            AbstractC3298c1.a.m14004i(layout, this.f56145d, 0, 0, 0.0f, 4, null);
            AbstractC3298c1.a.m14004i(layout, this.f56146e, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m45644a(aVar);
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final RoundedCornerShape m45607A(Integer num, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1552226880);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1552226880, i14, -1, "com.expediagroup.egds.components.core.composables.getButtonShape (EGDSButton.kt:668)");
        }
        interfaceC3048a.mo12271u(169099843);
        C42759h c42759hM134760k = num == null ? null : C42759h.m134760k(C36377f.m108771b(num.intValue(), interfaceC3048a, i14 & 14));
        interfaceC3048a.mo12262r();
        RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(c42759hM134760k == null ? C18518c.f60317a.m48242R(interfaceC3048a, C18518c.f60318b) : c42759hM134760k.m134769v());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return roundedCornerShapeM8720d;
    }

    /* renamed from: B */
    public static final Pair<C42759h, C42759h> m45608B(EGDSButtonDimens eGDSButtonDimens, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(554178650);
        if (C3049b.m12463J()) {
            C3049b.m12472S(554178650, i14, -1, "com.expediagroup.egds.components.core.composables.getButtonSizes (EGDSButton.kt:711)");
        }
        float fM223050a = C71327f.m223050a(eGDSButtonDimens.getHeight(), interfaceC3048a, 0);
        Integer width = eGDSButtonDimens.getWidth();
        C42759h c42759hM134760k = width == null ? null : C42759h.m134760k(C71327f.m223050a(width.intValue(), interfaceC3048a, 0));
        Pair<C42759h, C42759h> pair = new Pair<>(C42759h.m134760k(fM223050a), C42759h.m134760k(c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.INSTANCE.m134772c()));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pair;
    }

    /* renamed from: C */
    public static final InterfaceC2006f1 m45609C(AbstractC82436f abstractC82436f, EGDSButtonIconDimens eGDSButtonIconDimens, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-2011501480);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2011501480, i14, -1, "com.expediagroup.egds.components.core.composables.iconPadding (EGDSButton.kt:722)");
        }
        C42759h c42759hM134760k = eGDSButtonIconDimens.getIconSpacing() == null ? null : C42759h.m134760k(C71327f.m223050a(eGDSButtonIconDimens.getIconSpacing().intValue(), interfaceC3048a, 0));
        float fM134769v = c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.m134762p(0);
        InterfaceC2006f1 interfaceC2006f1M7342e = abstractC82436f instanceof AbstractC82436f.Trailing ? C1998d1.m7342e(fM134769v, 0.0f, 0.0f, 0.0f, 14, null) : abstractC82436f instanceof AbstractC82436f.Leading ? C1998d1.m7342e(0.0f, 0.0f, fM134769v, 0.0f, 11, null) : C1998d1.m7338a(C42759h.m134762p(0));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7342e;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final float m45610D(xb3.AbstractC82441k r3, androidx.compose.runtime.InterfaceC3048a r4, int r5) {
        /*
            r0 = 427540439(0x197bbfd7, float:1.3015138E-23)
            r4.mo12271u(r0)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L12
            r1 = -1
            java.lang.String r2 = "com.expediagroup.egds.components.core.composables.offset (EGDSButton.kt:686)"
            androidx.compose.runtime.C3049b.m12472S(r0, r5, r1, r2)
        L12:
            boolean r5 = r3 instanceof xb3.AbstractC82441k.Tertiary
            r0 = 0
            if (r5 == 0) goto L66
            r5 = r3
            xb3.k$j r5 = (xb3.AbstractC82441k.Tertiary) r5
            xb3.c r1 = r5.getContentAlignment()
            xb3.c r2 = xb3.EnumC82433c.f340223e
            if (r1 == r2) goto L66
            xb3.h r3 = r3.getSize()
            xb3.d r3 = r3.getDimens()
            xb3.i r3 = r3.getSpacing()
            r1 = 0
            if (r3 == 0) goto L3c
            xb3.j r3 = r3.getInnerSpacing()
            if (r3 == 0) goto L3c
            java.lang.Integer r3 = r3.getTertiaryOffset()
            goto L3d
        L3c:
            r3 = r1
        L3d:
            if (r3 != 0) goto L40
            goto L4c
        L40:
            int r3 = r3.intValue()
            float r3 = jb3.C36377f.m108771b(r3, r4, r0)
            l2.h r1 = p396l2.C42759h.m134760k(r3)
        L4c:
            if (r1 == 0) goto L53
            float r3 = r1.m134769v()
            goto L58
        L53:
            float r3 = (float) r0
            float r3 = p396l2.C42759h.m134762p(r3)
        L58:
            xb3.c r5 = r5.getContentAlignment()
            xb3.c r0 = xb3.EnumC82433c.f340224f
            if (r5 != r0) goto L6b
            float r3 = -r3
            float r3 = p396l2.C42759h.m134762p(r3)
            goto L6b
        L66:
            float r3 = (float) r0
            float r3 = p396l2.C42759h.m134762p(r3)
        L6b:
            boolean r5 = androidx.compose.runtime.C3049b.m12463J()
            if (r5 == 0) goto L74
            androidx.compose.runtime.C3049b.m12471R()
        L74:
            r4.mo12262r()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.EGDSButtonKt.m45610D(xb3.k, androidx.compose.runtime.a, int):float");
    }

    /* renamed from: E */
    public static final InterfaceC3324l0 m45611E(InterfaceC3327m0 interfaceC3327m0, List<? extends InterfaceC3318j0> list, long j14) {
        if (list.size() != 2) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        InterfaceC3318j0 interfaceC3318j0 = list.get(0);
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = list.get(1).mo14089Y0(j14);
        int i14 = abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
        int i15 = abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        if (i14 != Integer.MAX_VALUE && i15 != Integer.MAX_VALUE) {
            j14 = C42753b.INSTANCE.m134736c(i14, i15);
        }
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, i14, i15, null, new C18397t(interfaceC3318j0.mo14089Y0(j14), abstractC3298c1Mo14089Y0), 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45612a(xb3.AbstractC82441k r35, java.lang.String r36, xb3.AbstractC82436f r37, long r38, long r40, long r42, androidx.compose.foundation.BorderStroke r44, boolean r45, boolean r46, kotlin.jvm.functions.Function0<kotlin.Unit> r47, androidx.compose.p019ui.Modifier r48, p002a0.InterfaceC0016l r49, java.lang.String r50, androidx.compose.runtime.InterfaceC3048a r51, int r52, int r53, int r54) {
        /*
            Method dump skipped, instructions count: 744
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.EGDSButtonKt.m45612a(xb3.k, java.lang.String, xb3.f, long, long, long, androidx.compose.foundation.j, boolean, boolean, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, a0.l, java.lang.String, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45613b(xb3.AbstractC82441k r31, xb3.AbstractC82436f r32, p002a0.InterfaceC0016l r33, androidx.compose.p019ui.Modifier r34, java.lang.String r35, java.lang.String r36, boolean r37, boolean r38, boolean r39, boolean r40, kotlin.jvm.functions.Function0<kotlin.Unit> r41, java.lang.String r42, androidx.compose.runtime.InterfaceC3048a r43, int r44, int r45, int r46) {
        /*
            Method dump skipped, instructions count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.EGDSButtonKt.m45613b(xb3.k, xb3.f, a0.l, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final void m45614c(AbstractC82441k abstractC82441k, AbstractC82436f abstractC82436f, long j14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        long j15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1271917434);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC82441k) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC82436f) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            j15 = j14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1271917434, i15, -1, "com.expediagroup.egds.components.core.composables.ButtonIcon (EGDSButton.kt:650)");
            }
            Integer drawable = abstractC82436f.getDrawable();
            if (drawable == null) {
                j15 = j14;
            } else {
                int iIntValue = drawable.intValue();
                EGDSButtonIconDimens iconDimens = abstractC82441k.getSize().getDimens().getIconDimens();
                String contentDescription = abstractC82436f.getContentDescription();
                if (contentDescription == null) {
                    contentDescription = "";
                }
                C2801r1.m11139a(C71326e.m223049c(iIntValue, interfaceC3048aMo12172C, 0), contentDescription, C3519q2.m15206a(C2043r1.m7587v(C1998d1.m7347j(Modifier.INSTANCE, m45609C(abstractC82436f, iconDimens, interfaceC3048aMo12172C, (i15 >> 3) & 14)), C71327f.m223050a(iconDimens.getIconSize(), interfaceC3048aMo12172C, 0)), "buttonIcon"), j14, interfaceC3048aMo12172C, ((i15 << 3) & 7168) | 8, 0);
                j15 = j14;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new C18383f(abstractC82441k, abstractC82436f, j15, i14));
        }
    }

    /* renamed from: d */
    public static final void m45615d(InterfaceC2035o1 interfaceC2035o1, String str, EGDSButtonLabelDimens eGDSButtonLabelDimens, long j14, String str2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2101899953);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2035o1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(eGDSButtonLabelDimens) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 2048 : 1024;
        }
        if ((i14 & 57344) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((46811 & i15) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2101899953, i15, -1, "com.expediagroup.egds.components.core.composables.ButtonLabel (EGDSButton.kt:623)");
            }
            if (eGDSButtonLabelDimens == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                int fontSize = eGDSButtonLabelDimens.getFontSize();
                int lineHeight = eGDSButtonLabelDimens.getLineHeight();
                long jM178521b = C57259a.m178521b(fontSize, interfaceC3048aMo12172C, 0);
                long jM178521b2 = C57259a.m178521b(lineHeight, interfaceC3048aMo12172C, 0);
                AbstractC7402n abstractC7402nM63398a = C21573d.m63398a();
                int iM99525a = C33519j.INSTANCE.m99525a();
                long jM134876f = C42774w.m134876f(0);
                int iM99604b = C33529t.INSTANCE.m99604b();
                FontWeight fontWeightM48529b = C18521f.f60322a.m48529b(interfaceC3048aMo12172C, C18521f.f60323b);
                TextStyle textStyleM32275a = C7835a.m32275a(interfaceC3048aMo12172C, 0);
                Modifier modifierMo7511a = interfaceC2035o1.mo7511a(C3519q2.m15206a(Modifier.INSTANCE, "buttonLabel"), 1.0f, false);
                interfaceC3048aMo12172C.mo12271u(1496821275);
                boolean z14 = (i15 & 57344) == 16384;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new C18384g(str2);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierMo7511a, false, (Function1) objMo12199O, 1, null);
                C33519j c33519jM99518h = C33519j.m99518h(iM99525a);
                int i16 = i15 >> 3;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(str, modifierM241498f, j14, jM178521b, null, fontWeightM48529b, abstractC7402nM63398a, jM134876f, null, c33519jM99518h, jM178521b2, iM99604b, false, 2, 0, null, textStyleM32275a, interfaceC3048a2, (i16 & 14) | 14155776 | (i16 & 896), 3120, 53520);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new C18385h(interfaceC2035o1, str, eGDSButtonLabelDimens, j14, str2, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45616e(float r14, androidx.compose.p019ui.graphics.InterfaceC3172f2 r15, androidx.compose.p019ui.Modifier r16, androidx.compose.runtime.InterfaceC3048a r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.EGDSButtonKt.m45616e(float, androidx.compose.ui.graphics.f2, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45617f(@org.jetbrains.annotations.NotNull xb3.EGDSButtonAttributes r17, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r18, androidx.compose.p019ui.Modifier r19, p002a0.InterfaceC0016l r20, androidx.compose.runtime.InterfaceC3048a r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.EGDSButtonKt.m45617f(xb3.a, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, a0.l, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010a  */
    @kotlin.Deprecated
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45618g(@org.jetbrains.annotations.NotNull xb3.AbstractC82441k r21, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.p019ui.Modifier r23, xb3.AbstractC82436f r24, java.lang.String r25, java.lang.String r26, boolean r27, boolean r28, boolean r29, p002a0.InterfaceC0016l r30, androidx.compose.runtime.InterfaceC3048a r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.EGDSButtonKt.m45618g(xb3.k, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, xb3.f, java.lang.String, java.lang.String, boolean, boolean, boolean, a0.l, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0111  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45619h(@org.jetbrains.annotations.NotNull xb3.AbstractC82441k r31, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.p019ui.Modifier r33, xb3.AbstractC82436f r34, java.lang.String r35, java.lang.String r36, boolean r37, boolean r38, boolean r39, p002a0.InterfaceC0016l r40, java.lang.String r41, androidx.compose.runtime.InterfaceC3048a r42, int r43, int r44, int r45) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.EGDSButtonKt.m45619h(xb3.k, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, xb3.f, java.lang.String, java.lang.String, boolean, boolean, boolean, a0.l, java.lang.String, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0128  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45620i(@org.jetbrains.annotations.NotNull xb3.AbstractC82441k r34, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r35, androidx.compose.p019ui.Modifier r36, xb3.AbstractC82436f r37, java.lang.String r38, java.lang.String r39, boolean r40, boolean r41, boolean r42, boolean r43, p002a0.InterfaceC0016l r44, java.lang.String r45, androidx.compose.runtime.InterfaceC3048a r46, int r47, int r48, int r49) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.EGDSButtonKt.m45620i(xb3.k, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, xb3.f, java.lang.String, java.lang.String, boolean, boolean, boolean, boolean, a0.l, java.lang.String, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0109  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45621j(xb3.AbstractC82441k r42, xb3.AbstractC82436f r43, p002a0.InterfaceC0016l r44, androidx.compose.p019ui.Modifier r45, java.lang.String r46, boolean r47, boolean r48, boolean r49, boolean r50, kotlin.jvm.functions.Function0<kotlin.Unit> r51, java.lang.String r52, androidx.compose.runtime.InterfaceC3048a r53, int r54, int r55, int r56) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 897
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.EGDSButtonKt.m45621j(xb3.k, xb3.f, a0.l, androidx.compose.ui.Modifier, java.lang.String, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:201:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0114  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45622k(java.lang.String r28, xb3.AbstractC82441k r29, xb3.AbstractC82436f r30, long r31, long r33, p002a0.InterfaceC0016l r35, androidx.compose.p019ui.Modifier r36, boolean r37, boolean r38, androidx.compose.foundation.BorderStroke r39, kotlin.jvm.functions.Function0<kotlin.Unit> r40, androidx.compose.runtime.InterfaceC3048a r41, int r42, int r43, int r44) {
        /*
            Method dump skipped, instructions count: 1135
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.EGDSButtonKt.m45622k(java.lang.String, xb3.k, xb3.f, long, long, a0.l, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.foundation.j, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: t */
    public static final Modifier m45631t(Modifier modifier, BorderStroke borderStroke, InterfaceC3172f2 interfaceC3172f2) {
        Modifier modifierM6643e;
        return (borderStroke == null || (modifierM6643e = BorderKt.m6643e(modifier, borderStroke, interfaceC3172f2)) == null) ? modifier : modifierM6643e;
    }

    /* renamed from: u */
    public static final Pair<Float, Color>[] m45632u(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        float dimension;
        interfaceC3048a.mo12271u(464951088);
        if (C3049b.m12463J()) {
            C3049b.m12472S(464951088, i14, -1, "com.expediagroup.egds.components.core.composables.buttonColorStops (EGDSButton.kt:751)");
        }
        List<Color> listM45635x = m45635x(interfaceC3048a, 0);
        TypedArray typedArrayObtainTypedArray = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().obtainTypedArray(C18376R.array.scrim__button__gradient_stops);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        int length = typedArrayObtainTypedArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i15 = 0; i15 < length; i15++) {
            int type = typedArrayObtainTypedArray.getType(i15);
            if (type == 4) {
                dimension = typedArrayObtainTypedArray.getFloat(i15, 0.0f);
            } else if (type == 5) {
                dimension = typedArrayObtainTypedArray.getDimension(i15, 0.0f);
            } else {
                if (type != 16) {
                    throw new InvalidParameterException();
                }
                dimension = typedArrayObtainTypedArray.getFloat(i15, 0.0f);
            }
            arrayList.add(Float.valueOf(dimension));
        }
        typedArrayObtainTypedArray.recycle();
        Iterator it = arrayList.iterator();
        List<Color> list = listM45635x;
        Iterator<T> it4 = list.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(C41064g.m123540y(arrayList, 10), C41064g.m123540y(list, 10)));
        while (it.hasNext() && it4.hasNext()) {
            arrayList2.add(TuplesKt.m122991a(Float.valueOf(((Number) it.next()).floatValue() / ((Number) CollectionsKt.m123304G0(arrayList)).floatValue()), Color.m13116j(((Color) it4.next()).getValue())));
        }
        Pair<Float, Color>[] pairArr = (Pair[]) arrayList2.toArray(new Pair[0]);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pairArr;
    }

    /* renamed from: v */
    public static final float m45633v(EGDSButtonDimens eGDSButtonDimens, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1170664541);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1170664541, i14, -1, "com.expediagroup.egds.components.core.composables.buttonElevation (EGDSButton.kt:719)");
        }
        Integer elevation = eGDSButtonDimens.getElevation();
        C42759h c42759hM134760k = elevation == null ? null : C42759h.m134760k(C71327f.m223050a(elevation.intValue(), interfaceC3048a, 0));
        float fM134769v = c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.m134762p(0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134769v;
    }

    /* renamed from: w */
    public static final InterfaceC2006f1 m45634w(AbstractC82441k abstractC82441k, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1677478460);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1677478460, i14, -1, "com.expediagroup.egds.components.core.composables.buttonPadding (EGDSButton.kt:700)");
        }
        EGDSButtonSpacing spacing = abstractC82441k.getSize().getDimens().getSpacing();
        EGDSButtonSpacingDimens outerSpacing = spacing != null ? spacing.getOuterSpacing() : null;
        InterfaceC2006f1 interfaceC2006f1M7338a = ((abstractC82441k instanceof AbstractC82441k.d) || outerSpacing == null) ? C1998d1.m7338a(C42759h.m134762p(0)) : C1998d1.m7339b(C71327f.m223050a(outerSpacing.getHorizontal(), interfaceC3048a, 0), C71327f.m223050a(outerSpacing.getVertical(), interfaceC3048a, 0));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7338a;
    }

    /* renamed from: x */
    public static final List<Color> m45635x(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(1886386181);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1886386181, i14, -1, "com.expediagroup.egds.components.core.composables.buttonScrimColors (EGDSButton.kt:772)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        List<Color> listM123530q = eGDSColorTheme != null ? C41063f.m123530q(Color.m13116j(Color.m13120n(eGDSColorTheme.getSurface(), 0.75f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m13116j(Color.m13120n(eGDSColorTheme.getSurface(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null))) : null;
        if (listM123530q == null) {
            int[] iArrM223051b = C71327f.m223051b(C18376R.array.scrim__button__gradient_colors, interfaceC3048a, 0);
            ArrayList arrayList = new ArrayList(iArrM223051b.length);
            for (int i15 : iArrM223051b) {
                arrayList.add(Color.m13116j(ColorKt.Color(i15)));
            }
            listM123530q = arrayList;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return listM123530q;
    }

    /* renamed from: y */
    public static final InterfaceC2006f1 m45636y(AbstractC82441k abstractC82441k, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1716424637);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1716424637, i14, -1, "com.expediagroup.egds.components.core.composables.contentPadding (EGDSButton.kt:671)");
        }
        EGDSButtonSpacing spacing = abstractC82441k.getSize().getDimens().getSpacing();
        InterfaceC2006f1 interfaceC2006f1M7338a = null;
        EGDSButtonSpacingDimens innerSpacing = spacing != null ? spacing.getInnerSpacing() : null;
        if (innerSpacing != null) {
            float fM223050a = C71327f.m223050a(innerSpacing.getHorizontal(), interfaceC3048a, 0);
            float fM223050a2 = C71327f.m223050a(innerSpacing.getVertical(), interfaceC3048a, 0);
            interfaceC2006f1M7338a = C1998d1.m7341d(fM223050a, fM223050a2, fM223050a, fM223050a2);
        }
        if (interfaceC2006f1M7338a == null) {
            interfaceC2006f1M7338a = C1998d1.m7338a(C42759h.m134762p(0));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7338a;
    }

    /* renamed from: z */
    public static final Modifier m45637z(Modifier modifier, EGDSButtonDimens eGDSButtonDimens) {
        return C3093f.m12880c(modifier, null, new C18396s(eGDSButtonDimens), 1, null);
    }
}
