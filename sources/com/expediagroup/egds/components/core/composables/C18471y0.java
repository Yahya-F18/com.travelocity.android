package com.expediagroup.egds.components.core.composables;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.text.C2370c;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2797q1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.graphics.SolidColor;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import cb3.C7835a;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.expediagroup.egds.tokens.C18526k;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import dd3.EnumC21643f;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import jr3.C37921a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C72522f;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import ob3.C57260b;
import od3.C57372a;
import od3.C57377f;
import od3.EGDSTypeaheadDefaultAttributes;
import od3.EGDSTypeaheadList;
import od3.EGDSTypeaheadListItem;
import od3.EGDSTypeaheadNestedListItem;
import od3.EmptyResultAttributes;
import od3.InterfaceC57374c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p307i2.C33529t;
import p396l2.C42759h;
import p607t1.C71326e;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.TextStyle;
import pc3.EnumC59867a;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import za3.C87005e;
import za3.C87006f;

/* compiled from: EGDSTypeahead.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÏ\u0001\u0010\u001a\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u00122\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u000f2\b\b\u0002\u0010\u0019\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u008b\u0001\u0010\u001c\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0019\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a;\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a;\u0010\"\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\"\u0010 \u001a\u001f\u0010#\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0012H\u0003¢\u0006\u0004\b#\u0010$\u001a/\u0010'\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010%\u001a\u00020\u000f2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b'\u0010(\u001a%\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00122\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0003¢\u0006\u0004\b*\u0010+\u001as\u0010.\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u00122\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u000fH\u0003¢\u0006\u0004\b.\u0010/\u001a!\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u000f2\b\u0010-\u001a\u0004\u0018\u00010,H\u0003¢\u0006\u0004\b1\u00102\u001a\u000f\u00103\u001a\u00020\u000fH\u0003¢\u0006\u0004\b3\u00104\u001a1\u00109\u001a\u00020\u0006*\u0002052\u0006\u00107\u001a\u0002062\u0006\u0010\u0015\u001a\u00020\u00122\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0003¢\u0006\u0004\b9\u0010:\u001a\u000f\u0010;\u001a\u00020\u0006H\u0003¢\u0006\u0004\b;\u0010<\u001a\u0019\u0010=\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010,H\u0003¢\u0006\u0004\b=\u0010>\u001a\u0019\u0010?\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010,H\u0003¢\u0006\u0004\b?\u0010>\u001a;\u0010A\u001a\u00020\u00062\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0003¢\u0006\u0004\bA\u0010B\u001a=\u0010F\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u00012\u0006\u0010E\u001a\u00020D2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0003¢\u0006\u0004\bF\u0010G\u001a5\u0010J\u001a\u00020\u00062\u0006\u0010I\u001a\u00020H2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0003¢\u0006\u0004\bJ\u0010K\u001a\u001b\u0010M\u001a\u00020\u0006*\u0002052\u0006\u0010L\u001a\u000206H\u0003¢\u0006\u0004\bM\u0010N\u001aC\u0010Q\u001a\u00020\u0006*\u0002052\u0006\u0010O\u001a\u0002062\u0006\u0010P\u001a\u0002062\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\bQ\u0010R\u001a\u000f\u0010T\u001a\u00020SH\u0003¢\u0006\u0004\bT\u0010U\u001a#\u0010X\u001a\u00020\f*\u0002052\u0006\u0010V\u001a\u0002062\u0006\u0010W\u001a\u000206H\u0003¢\u0006\u0004\bX\u0010Y\u001a3\u0010[\u001a\u00020\f*\u0002052\u0006\u0010Z\u001a\u00020\u000f2\u0006\u0010P\u001a\u0002062\u0006\u0010L\u001a\u0002062\u0006\u0010O\u001a\u000206H\u0003¢\u0006\u0004\b[\u0010\\\u001a\u000f\u0010]\u001a\u00020SH\u0003¢\u0006\u0004\b]\u0010U\u001a'\u0010a\u001a\u00020\u00122\u0006\u0010_\u001a\u00020^2\u0006\u0010Z\u001a\u00020\u000f2\u0006\u0010`\u001a\u00020\u0012H\u0002¢\u0006\u0004\ba\u0010b\u001a\u0017\u0010d\u001a\u00020\u00062\u0006\u0010c\u001a\u00020\u0012H\u0003¢\u0006\u0004\bd\u0010e\u001a%\u0010h\u001a\u00020\u00122\u0006\u0010g\u001a\u00020f2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\bh\u0010i\u001a+\u0010n\u001a\u00020\f*\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010k\u001a\u00020j2\u0006\u0010m\u001a\u00020lH\u0003¢\u0006\u0004\bn\u0010o¨\u0006p"}, m122960d2 = {"", "Lod3/d;", "items", "Lod3/b;", "defaultAttributes", "Lkotlin/Function0;", "", "onDismissRequest", "onMyLocationClick", "Lkotlin/Function1;", "Lod3/c;", "onItemClick", "Landroidx/compose/ui/Modifier;", "modifier", "defaultItems", "", "showTypeahead", "googleAttribution", "", "onInputChange", "showLoadingContent", "inputText", "Lod3/f;", "multiSelectAttributes", "focusInputWhenShown", "showSearchInputTextItem", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Lod3/b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/util/List;ZZLkotlin/jvm/functions/Function1;ZLjava/lang/String;Lod3/f;ZZLandroidx/compose/runtime/a;III)V", "m", "(Ljava/util/List;Lod3/b;Ljava/util/List;Ljava/lang/String;Lod3/f;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZZZLandroidx/compose/runtime/a;II)V", "placeholder", "s", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", "inputPlaceholder", "q", "g", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "usesGoogleApi", "googleAttributeDescription", "p", "(Lod3/f;ZLjava/lang/String;Landroidx/compose/runtime/a;II)V", "myLocationText", "k", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lod3/h;", "emptyResultAttributes", "n", "(Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;ZLjava/lang/String;Lod3/h;Lod3/f;ZLandroidx/compose/runtime/a;II)V", "isInputEmpty", PhoneLaunchActivity.TAG, "(ZLod3/h;Landroidx/compose/runtime/a;I)V", "U", "(Landroidx/compose/runtime/a;I)Z", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "Landroidx/constraintlayout/compose/g;", "inputCloseBtnRef", "onClearClick", "b", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "j", "(Landroidx/compose/runtime/a;I)V", "d", "(Lod3/h;Landroidx/compose/runtime/a;I)V", "e", "listItems", "h", "(Ljava/util/List;Lod3/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "dataItem", "Lod3/e;", "listItem", "i", "(Lod3/d;Lod3/e;Lod3/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lod3/g;", "nestedListItem", "l", "(Lod3/g;Lod3/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "inputDividerRef", "r", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/compose/runtime/a;I)V", "bottomRef", "innerContentRef", "o", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;ZLod3/f;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "W", "(Landroidx/compose/runtime/a;I)F", "inputTextRef", "clearInputRef", "T", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "multiSelect", "R", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;ZLandroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "X", "Landroid/content/Context;", "context", TextNodeElement.JSON_PROPERTY_TEXT, "V", "(Landroid/content/Context;ZLjava/lang/String;)Ljava/lang/String;", "triggerLabel", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Landroid/content/res/Resources;", "resources", "S", "(Landroid/content/res/Resources;Ljava/util/List;)Ljava/lang/String;", "La0/l;", "interactionSource", "Landroidx/compose/ui/focus/y;", "focusRequester", "Q", "(Landroidx/compose/ui/Modifier;ZLa0/l;Landroidx/compose/ui/focus/y;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.y0 */
/* loaded from: classes7.dex */
public final class C18471y0 {

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58510d;

        /* renamed from: e */
        public final /* synthetic */ int f58511e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, int i14) {
            super(2);
            this.f58510d = str;
            this.f58511e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18471y0.m46528a(this.f58510d, interfaceC3048a, C53512x1.m167679a(this.f58511e | 1));
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$a0 */
    public static final class a0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTypeaheadList> f58512d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTypeaheadDefaultAttributes f58513e;

        /* renamed from: f */
        public final /* synthetic */ List<EGDSTypeaheadList> f58514f;

        /* renamed from: g */
        public final /* synthetic */ String f58515g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f58516h;

        /* renamed from: i */
        public final /* synthetic */ Function1<InterfaceC57374c, Unit> f58517i;

        /* renamed from: j */
        public final /* synthetic */ boolean f58518j;

        /* renamed from: k */
        public final /* synthetic */ boolean f58519k;

        /* renamed from: l */
        public final /* synthetic */ boolean f58520l;

        /* renamed from: m */
        public final /* synthetic */ int f58521m;

        /* renamed from: n */
        public final /* synthetic */ int f58522n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a0(List<EGDSTypeaheadList> list, EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes, List<EGDSTypeaheadList> list2, String str, C57377f c57377f, Function0<Unit> function0, Function1<? super InterfaceC57374c, Unit> function1, boolean z14, boolean z15, boolean z16, int i14, int i15) {
            super(2);
            this.f58512d = list;
            this.f58513e = eGDSTypeaheadDefaultAttributes;
            this.f58514f = list2;
            this.f58515g = str;
            this.f58516h = function0;
            this.f58517i = function1;
            this.f58518j = z14;
            this.f58519k = z15;
            this.f58520l = z16;
            this.f58521m = i14;
            this.f58522n = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18471y0.m46540m(this.f58512d, this.f58513e, this.f58514f, this.f58515g, null, this.f58516h, this.f58517i, this.f58518j, this.f58519k, this.f58520l, interfaceC3048a, C53512x1.m167679a(this.f58521m | 1), this.f58522n);
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$b */
    public static final class b extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final b f58523d = new b();

        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m46554a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m46554a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$b0 */
    public static final class b0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f58524d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b0(C3673l0 c3673l0) {
            super(1);
            this.f58524d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f58524d);
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ConstraintLayoutScope f58525d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f58526e;

        /* renamed from: f */
        public final /* synthetic */ String f58527f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f58528g;

        /* renamed from: h */
        public final /* synthetic */ int f58529h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, String str, Function0<Unit> function0, int i14) {
            super(2);
            this.f58525d = constraintLayoutScope;
            this.f58526e = c3662g;
            this.f58527f = str;
            this.f58528g = function0;
            this.f58529h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18471y0.m46529b(this.f58525d, this.f58526e, this.f58527f, this.f58528g, interfaceC3048a, C53512x1.m167679a(this.f58529h | 1));
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$c0 */
    public static final class c0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f58530d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f58531e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f58532f;

        /* renamed from: g */
        public final /* synthetic */ EGDSTypeaheadDefaultAttributes f58533g;

        /* renamed from: h */
        public final /* synthetic */ boolean f58534h;

        /* renamed from: i */
        public final /* synthetic */ int f58535i;

        /* renamed from: j */
        public final /* synthetic */ Function0 f58536j;

        /* renamed from: k */
        public final /* synthetic */ List f58537k;

        /* renamed from: l */
        public final /* synthetic */ List f58538l;

        /* renamed from: m */
        public final /* synthetic */ Function1 f58539m;

        /* renamed from: n */
        public final /* synthetic */ boolean f58540n;

        /* renamed from: o */
        public final /* synthetic */ String f58541o;

        /* renamed from: p */
        public final /* synthetic */ boolean f58542p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c0(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, C57377f c57377f, EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes, boolean z14, int i15, Function0 function02, List list, List list2, Function1 function1, boolean z15, String str, boolean z16) {
            super(2);
            this.f58531e = constraintLayoutScope;
            this.f58532f = function0;
            this.f58533g = eGDSTypeaheadDefaultAttributes;
            this.f58534h = z14;
            this.f58535i = i15;
            this.f58536j = function02;
            this.f58537k = list;
            this.f58538l = list2;
            this.f58539m = function1;
            this.f58540n = z15;
            this.f58541o = str;
            this.f58542p = z16;
            this.f58530d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f58531e.getHelpersHashCode();
            this.f58531e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f58531e;
            interfaceC3048a.mo12271u(-1579543667);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            int i15 = ConstraintLayoutScope.f20191i;
            C18471y0.m46545r(constraintLayoutScope, c3662gM15583a, interfaceC3048a, i15 | 8);
            C2080b.m7739a(C18471y0.m46521R(constraintLayoutScope, false, c3662gM15584b, c3662gM15583a, c3662gM15585c, interfaceC3048a, i15 | 8), null, C1998d1.m7340c(0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 1, null), false, null, null, null, false, new z(this.f58536j, null, this.f58533g, this.f58537k, this.f58538l, this.f58539m, this.f58540n, this.f58541o, this.f58542p), interfaceC3048a, 0, Constants.SWIPE_THRESHOLD_VELOCITY);
            C18471y0.m46542o(constraintLayoutScope, c3662gM15585c, c3662gM15584b, this.f58534h, null, this.f58533g.getGoogleAttributeDescription(), interfaceC3048a, 32776 | i15 | ((this.f58535i >> 12) & 7168), 0);
            interfaceC3048a.mo12262r();
            if (this.f58531e.getHelpersHashCode() != helpersHashCode) {
                this.f58532f.invoke();
            }
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$d */
    public static final class d extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public static final d f58543d = new d();

        public d() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$d0 */
    public static final class d0 extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC57374c, Unit> f58544d;

        /* renamed from: e */
        public final /* synthetic */ String f58545e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d0(Function1<? super InterfaceC57374c, Unit> function1, String str) {
            super(0);
            this.f58544d = function1;
            this.f58545e = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f58544d.invoke(new EGDSTypeaheadListItem(this.f58545e, null, null, 4, null));
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$e */
    public static final class e extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58546d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f58547e;

        /* renamed from: f */
        public final /* synthetic */ EGDSTypeaheadDefaultAttributes f58548f;

        /* renamed from: g */
        public final /* synthetic */ boolean f58549g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(String str, Function1<? super String, Unit> function1, EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes, boolean z14) {
            super(3);
            this.f58546d = str;
            this.f58547e = function1;
            this.f58548f = eGDSTypeaheadDefaultAttributes;
            this.f58549g = z14;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2035o1 $receiver, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1841607465, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSTypehead.<anonymous>.<anonymous> (EGDSTypeahead.kt:147)");
            }
            C18471y0.m46546s(this.f58546d, this.f58547e, this.f58548f.getInputPlaceholder(), this.f58549g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$e0 */
    public static final class e0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC57374c, Unit> f58550d;

        /* renamed from: e */
        public final /* synthetic */ String f58551e;

        /* compiled from: EGDSTypeahead.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: com.expediagroup.egds.components.core.composables.y0$e0$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<InterfaceC57374c, Unit> f58552d;

            /* renamed from: e */
            public final /* synthetic */ String f58553e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super InterfaceC57374c, Unit> function1, String str) {
                super(0);
                this.f58552d = function1;
                this.f58553e = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f58552d.invoke(new EGDSTypeaheadListItem(this.f58553e, null, null, 6, null));
            }
        }

        /* compiled from: EGDSTypeahead.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.y0$e0$b */
        public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final b f58554d = new b();

            public b() {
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
                C77035t.m241666u0(semantics, "TypeaheadSearchContentRow");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e0(Function1<? super InterfaceC57374c, Unit> function1, String str) {
            super(2);
            this.f58550d = function1;
            this.f58551e = str;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1066178051, i14, -1, "com.expediagroup.egds.components.core.composables.TypeaheadContent.<anonymous> (EGDSTypeahead.kt:509)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(companion, 0.0f, 1, null), C18471y0.m46527X(interfaceC3048a, 0), 0.0f, 2, null);
            interfaceC3048a.mo12271u(994142251);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f58550d) | interfaceC3048a.mo12268t(this.f58551e);
            Function1<InterfaceC57374c, Unit> function1 = this.f58550d;
            String str = this.f58551e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(function1, str);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(C2258n.m8471d(modifierM7350m, false, null, null, (Function0) objMo12199O, 7, null), false, b.f58554d, 1, null);
            String str2 = this.f58551e;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241498f);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            AbstractC31158c abstractC31158cM48543L = C18522g.f60324a.m48543L(interfaceC3048a, C18522g.f60325b);
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            C57372a c57372a = C57372a.f227989a;
            C18470y.m46502c(abstractC31158cM48543L, enumC59867a, c57372a.m179164i(interfaceC3048a, 6), null, null, interfaceC3048a, 56, 24);
            C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48225O6(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            C2711a4.m10603b(C71330i.m223057b(C18376R.string.typeahead_search, interfaceC3048a, 0) + " \"" + str2 + "\"", null, c57372a.m179167l(interfaceC3048a, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228471P0(interfaceC3048a, C72522f.f292893b), interfaceC3048a, 0), interfaceC3048a, 0, 0, 65530);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTypeaheadList> f58555d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTypeaheadDefaultAttributes f58556e;

        /* renamed from: f */
        public final /* synthetic */ List<EGDSTypeaheadList> f58557f;

        /* renamed from: g */
        public final /* synthetic */ String f58558g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f58559h;

        /* renamed from: i */
        public final /* synthetic */ Function1<InterfaceC57374c, Unit> f58560i;

        /* renamed from: j */
        public final /* synthetic */ boolean f58561j;

        /* renamed from: k */
        public final /* synthetic */ boolean f58562k;

        /* renamed from: l */
        public final /* synthetic */ boolean f58563l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(List<EGDSTypeaheadList> list, EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes, List<EGDSTypeaheadList> list2, String str, C57377f c57377f, Function0<Unit> function0, Function1<? super InterfaceC57374c, Unit> function1, boolean z14, boolean z15, boolean z16) {
            super(2);
            this.f58555d = list;
            this.f58556e = eGDSTypeaheadDefaultAttributes;
            this.f58557f = list2;
            this.f58558g = str;
            this.f58559h = function0;
            this.f58560i = function1;
            this.f58561j = z14;
            this.f58562k = z15;
            this.f58563l = z16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1923032125, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSTypehead.<anonymous>.<anonymous> (EGDSTypeahead.kt:155)");
            }
            C18471y0.m46540m(this.f58555d, this.f58556e, this.f58557f, this.f58558g, null, this.f58559h, this.f58560i, this.f58561j, this.f58562k, this.f58563l, interfaceC3048a, 33288, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$f0 */
    public static final class f0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTypeaheadList> f58564d;

        /* renamed from: e */
        public final /* synthetic */ List<EGDSTypeaheadList> f58565e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC57374c, Unit> f58566f;

        /* renamed from: g */
        public final /* synthetic */ boolean f58567g;

        /* renamed from: h */
        public final /* synthetic */ String f58568h;

        /* renamed from: i */
        public final /* synthetic */ EmptyResultAttributes f58569i;

        /* renamed from: j */
        public final /* synthetic */ boolean f58570j;

        /* renamed from: k */
        public final /* synthetic */ int f58571k;

        /* renamed from: l */
        public final /* synthetic */ int f58572l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f0(List<EGDSTypeaheadList> list, List<EGDSTypeaheadList> list2, Function1<? super InterfaceC57374c, Unit> function1, boolean z14, String str, EmptyResultAttributes emptyResultAttributes, C57377f c57377f, boolean z15, int i14, int i15) {
            super(2);
            this.f58564d = list;
            this.f58565e = list2;
            this.f58566f = function1;
            this.f58567g = z14;
            this.f58568h = str;
            this.f58569i = emptyResultAttributes;
            this.f58570j = z15;
            this.f58571k = i14;
            this.f58572l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18471y0.m46541n(this.f58564d, this.f58565e, this.f58566f, this.f58567g, this.f58568h, this.f58569i, null, this.f58570j, interfaceC3048a, C53512x1.m167679a(this.f58571k | 1), this.f58572l);
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58573d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f58574e;

        /* renamed from: f */
        public final /* synthetic */ EGDSTypeaheadDefaultAttributes f58575f;

        /* renamed from: g */
        public final /* synthetic */ boolean f58576g;

        /* renamed from: h */
        public final /* synthetic */ List<EGDSTypeaheadList> f58577h;

        /* renamed from: i */
        public final /* synthetic */ List<EGDSTypeaheadList> f58578i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f58579j;

        /* renamed from: k */
        public final /* synthetic */ Function1<InterfaceC57374c, Unit> f58580k;

        /* renamed from: l */
        public final /* synthetic */ boolean f58581l;

        /* renamed from: m */
        public final /* synthetic */ boolean f58582m;

        /* renamed from: n */
        public final /* synthetic */ boolean f58583n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(String str, Function1<? super String, Unit> function1, EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes, boolean z14, List<EGDSTypeaheadList> list, List<EGDSTypeaheadList> list2, C57377f c57377f, Function0<Unit> function0, Function1<? super InterfaceC57374c, Unit> function12, boolean z15, boolean z16, boolean z17) {
            super(2);
            this.f58573d = str;
            this.f58574e = function1;
            this.f58575f = eGDSTypeaheadDefaultAttributes;
            this.f58576g = z14;
            this.f58577h = list;
            this.f58578i = list2;
            this.f58579j = function0;
            this.f58580k = function12;
            this.f58581l = z15;
            this.f58582m = z16;
            this.f58583n = z17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-519793714, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSTypehead.<anonymous>.<anonymous> (EGDSTypeahead.kt:175)");
            }
            String str = this.f58573d;
            Function1<String, Unit> function1 = this.f58574e;
            EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes = this.f58575f;
            boolean z14 = this.f58576g;
            List<EGDSTypeaheadList> list = this.f58577h;
            List<EGDSTypeaheadList> list2 = this.f58578i;
            Function0<Unit> function0 = this.f58579j;
            Function1<InterfaceC57374c, Unit> function12 = this.f58580k;
            boolean z15 = this.f58581l;
            boolean z16 = this.f58582m;
            boolean z17 = this.f58583n;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18471y0.m46546s(str, function1, eGDSTypeaheadDefaultAttributes.getInputPlaceholder(), z14, interfaceC3048a, 0);
            C18471y0.m46540m(list, eGDSTypeaheadDefaultAttributes, list2, str, null, function0, function12, z15, z16, z17, interfaceC3048a, 33288, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$g0 */
    public static final class g0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ConstraintLayoutScope f58584d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f58585e;

        /* renamed from: f */
        public final /* synthetic */ C3662g f58586f;

        /* renamed from: g */
        public final /* synthetic */ boolean f58587g;

        /* renamed from: h */
        public final /* synthetic */ String f58588h;

        /* renamed from: i */
        public final /* synthetic */ int f58589i;

        /* renamed from: j */
        public final /* synthetic */ int f58590j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g0(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, C3662g c3662g2, boolean z14, C57377f c57377f, String str, int i14, int i15) {
            super(2);
            this.f58584d = constraintLayoutScope;
            this.f58585e = c3662g;
            this.f58586f = c3662g2;
            this.f58587g = z14;
            this.f58588h = str;
            this.f58589i = i14;
            this.f58590j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18471y0.m46542o(this.f58584d, this.f58585e, this.f58586f, this.f58587g, null, this.f58588h, interfaceC3048a, C53512x1.m167679a(this.f58589i | 1), this.f58590j);
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTypeaheadList> f58591d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTypeaheadDefaultAttributes f58592e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f58593f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f58594g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC57374c, Unit> f58595h;

        /* renamed from: i */
        public final /* synthetic */ Modifier f58596i;

        /* renamed from: j */
        public final /* synthetic */ List<EGDSTypeaheadList> f58597j;

        /* renamed from: k */
        public final /* synthetic */ boolean f58598k;

        /* renamed from: l */
        public final /* synthetic */ boolean f58599l;

        /* renamed from: m */
        public final /* synthetic */ Function1<String, Unit> f58600m;

        /* renamed from: n */
        public final /* synthetic */ boolean f58601n;

        /* renamed from: o */
        public final /* synthetic */ String f58602o;

        /* renamed from: p */
        public final /* synthetic */ boolean f58603p;

        /* renamed from: q */
        public final /* synthetic */ boolean f58604q;

        /* renamed from: r */
        public final /* synthetic */ int f58605r;

        /* renamed from: s */
        public final /* synthetic */ int f58606s;

        /* renamed from: t */
        public final /* synthetic */ int f58607t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(List<EGDSTypeaheadList> list, EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes, Function0<Unit> function0, Function0<Unit> function02, Function1<? super InterfaceC57374c, Unit> function1, Modifier modifier, List<EGDSTypeaheadList> list2, boolean z14, boolean z15, Function1<? super String, Unit> function12, boolean z16, String str, C57377f c57377f, boolean z17, boolean z18, int i14, int i15, int i16) {
            super(2);
            this.f58591d = list;
            this.f58592e = eGDSTypeaheadDefaultAttributes;
            this.f58593f = function0;
            this.f58594g = function02;
            this.f58595h = function1;
            this.f58596i = modifier;
            this.f58597j = list2;
            this.f58598k = z14;
            this.f58599l = z15;
            this.f58600m = function12;
            this.f58601n = z16;
            this.f58602o = str;
            this.f58603p = z17;
            this.f58604q = z18;
            this.f58605r = i14;
            this.f58606s = i15;
            this.f58607t = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18471y0.m46530c(this.f58591d, this.f58592e, this.f58593f, this.f58594g, this.f58595h, this.f58596i, this.f58597j, this.f58598k, this.f58599l, this.f58600m, this.f58601n, this.f58602o, null, this.f58603p, this.f58604q, interfaceC3048a, C53512x1.m167679a(this.f58605r | 1), C53512x1.m167679a(this.f58606s), this.f58607t);
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$h0 */
    public static final class h0 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f58608d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h0(C3662g c3662g) {
            super(1);
            this.f58608d = c3662g;
        }

        /* renamed from: a */
        public final void m46555a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f58608d.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m46555a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EmptyResultAttributes f58609d;

        /* renamed from: e */
        public final /* synthetic */ int f58610e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(EmptyResultAttributes emptyResultAttributes, int i14) {
            super(2);
            this.f58609d = emptyResultAttributes;
            this.f58610e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18471y0.m46531d(this.f58609d, interfaceC3048a, C53512x1.m167679a(this.f58610e | 1));
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$i0 */
    public static final class i0 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final i0 f58611d = new i0();

        public i0() {
            super(1);
        }

        /* renamed from: a */
        public final void m46556a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m46556a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EmptyResultAttributes f58612d;

        /* renamed from: e */
        public final /* synthetic */ int f58613e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(EmptyResultAttributes emptyResultAttributes, int i14) {
            super(2);
            this.f58612d = emptyResultAttributes;
            this.f58613e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18471y0.m46532e(this.f58612d, interfaceC3048a, C53512x1.m167679a(this.f58613e | 1));
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$j0 */
    public static final class j0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f58614d;

        /* renamed from: e */
        public final /* synthetic */ String f58615e;

        /* renamed from: f */
        public final /* synthetic */ int f58616f;

        /* renamed from: g */
        public final /* synthetic */ int f58617g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j0(C57377f c57377f, boolean z14, String str, int i14, int i15) {
            super(2);
            this.f58614d = z14;
            this.f58615e = str;
            this.f58616f = i14;
            this.f58617g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18471y0.m46543p(null, this.f58614d, this.f58615e, interfaceC3048a, C53512x1.m167679a(this.f58616f | 1), this.f58617g);
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f58618d;

        /* renamed from: e */
        public final /* synthetic */ EmptyResultAttributes f58619e;

        /* renamed from: f */
        public final /* synthetic */ int f58620f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z14, EmptyResultAttributes emptyResultAttributes, int i14) {
            super(2);
            this.f58618d = z14;
            this.f58619e = emptyResultAttributes;
            this.f58620f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18471y0.m46533f(this.f58618d, this.f58619e, interfaceC3048a, C53512x1.m167679a(this.f58620f | 1));
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$k0 */
    public static final class k0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f58621d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k0(C3673l0 c3673l0) {
            super(1);
            this.f58621d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f58621d);
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58622d;

        /* renamed from: e */
        public final /* synthetic */ String f58623e;

        /* renamed from: f */
        public final /* synthetic */ int f58624f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, String str2, int i14) {
            super(2);
            this.f58622d = str;
            this.f58623e = str2;
            this.f58624f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18471y0.m46534g(this.f58622d, this.f58623e, interfaceC3048a, C53512x1.m167679a(this.f58624f | 1));
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$l0 */
    public static final class l0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f58625d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f58626e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f58627f;

        /* renamed from: g */
        public final /* synthetic */ String f58628g;

        /* renamed from: h */
        public final /* synthetic */ int f58629h;

        /* renamed from: i */
        public final /* synthetic */ boolean f58630i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC0016l f58631j;

        /* renamed from: k */
        public final /* synthetic */ C3143y f58632k;

        /* renamed from: l */
        public final /* synthetic */ Function1 f58633l;

        /* renamed from: m */
        public final /* synthetic */ String f58634m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l0(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, String str, int i15, boolean z14, InterfaceC0016l interfaceC0016l, C3143y c3143y, Function1 function1, String str2) {
            super(2);
            this.f58626e = constraintLayoutScope;
            this.f58627f = function0;
            this.f58628g = str;
            this.f58629h = i15;
            this.f58630i = z14;
            this.f58631j = interfaceC0016l;
            this.f58632k = c3143y;
            this.f58633l = function1;
            this.f58634m = str2;
            this.f58625d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f58626e.getHelpersHashCode();
            this.f58626e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f58626e;
            interfaceC3048a.mo12271u(-644439104);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            String str = this.f58628g;
            interfaceC3048a.mo12271u(1364687025);
            boolean z14 = (this.f58629h & 112) == 32;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new m0(this.f58633l);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            int i15 = ConstraintLayoutScope.f20191i;
            C18471y0.m46529b(constraintLayoutScope, c3662gM15584b, str, (Function0) objMo12199O, interfaceC3048a, i15 | 8 | ((this.f58629h << 6) & 896));
            TextStyle textStyleM228469O0 = C72522f.f292892a.m228469O0(interfaceC3048a, C72522f.f292893b);
            C57372a c57372a = C57372a.f227989a;
            TextStyle textStyleM257796c = TextStyle.m257796c(textStyleM228469O0, c57372a.m179160e(interfaceC3048a, 6), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, C7835a.m32276b(), null, 0, 0, null, 16252926, null);
            SolidColor solidColor = new SolidColor(c57372a.m179156a(interfaceC3048a, 6), null);
            Modifier modifierM46520Q = C18471y0.m46520Q(C18471y0.m46523T(constraintLayoutScope, c3662gM15583a, c3662gM15584b, interfaceC3048a, i15 | 8), this.f58630i, this.f58631j, this.f58632k, interfaceC3048a, ((this.f58629h >> 6) & 112) | 3456);
            String str2 = this.f58628g;
            interfaceC3048a.mo12271u(1364691049);
            boolean z15 = (this.f58629h & 112) == 32;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new n0(this.f58633l);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C2370c.m8914d(str2, (Function1) objMo12199O2, modifierM46520Q, false, false, textStyleM257796c, null, null, true, 0, 0, null, null, this.f58631j, solidColor, C76975c.m241308e(-1798927293, true, new o0(this.f58628g, this.f58634m), interfaceC3048a, 54), interfaceC3048a, (this.f58629h & 14) | 100663296, 199680, 7896);
            interfaceC3048a.mo12262r();
            if (this.f58626e.getHelpersHashCode() != helpersHashCode) {
                this.f58627f.invoke();
            }
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$m */
    public static final class m extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final m f58635d = new m();

        public m() {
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
            C77035t.m241666u0(semantics, "TypeaheadContentList");
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$m0 */
    public static final class m0 extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<String, Unit> f58636d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m0(Function1<? super String, Unit> function1) {
            super(0);
            this.f58636d = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f58636d.invoke("");
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$n */
    public static final class n extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final n f58637d = new n();

        public n() {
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
            C77035t.m241667v(semantics);
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "newText", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$n0 */
    public static final class n0 extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<String, Unit> f58638d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n0(Function1<? super String, Unit> function1) {
            super(1);
            this.f58638d = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String newText) {
            Intrinsics.checkNotNullParameter(newText, "newText");
            this.f58638d.invoke(newText);
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTypeaheadList> f58639d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC57374c, Unit> f58640e;

        /* renamed from: f */
        public final /* synthetic */ int f58641f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(List<EGDSTypeaheadList> list, C57377f c57377f, Function1<? super InterfaceC57374c, Unit> function1, int i14) {
            super(2);
            this.f58639d = list;
            this.f58640e = function1;
            this.f58641f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18471y0.m46535h(this.f58639d, null, this.f58640e, interfaceC3048a, C53512x1.m167679a(this.f58641f | 1));
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Function0;", "", "innerTextField", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$o0 */
    public static final class o0 extends Lambda implements Function3<Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58642d;

        /* renamed from: e */
        public final /* synthetic */ String f58643e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o0(String str, String str2) {
            super(3);
            this.f58642d = str;
            this.f58643e = str2;
        }

        /* renamed from: a */
        public final void m46557a(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> innerTextField, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
            if ((i14 & 14) == 0) {
                i14 |= interfaceC3048a.mo12203Q(innerTextField) ? 4 : 2;
            }
            if ((i14 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1798927293, i14, -1, "com.expediagroup.egds.components.core.composables.TypeaheadInput.<anonymous>.<anonymous> (EGDSTypeahead.kt:312)");
            }
            C18471y0.m46534g(this.f58642d, this.f58643e, interfaceC3048a, 0);
            innerTextField.invoke(interfaceC3048a, Integer.valueOf(i14 & 14));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit> function2, InterfaceC3048a interfaceC3048a, Integer num) {
            m46557a(function2, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$p */
    public static final class p extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC57374c, Unit> f58644d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTypeaheadListItem f58645e;

        /* renamed from: f */
        public final /* synthetic */ View f58646f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(Function1<? super InterfaceC57374c, Unit> function1, EGDSTypeaheadListItem eGDSTypeaheadListItem, View view, C57377f c57377f) {
            super(0);
            this.f58644d = function1;
            this.f58645e = eGDSTypeaheadListItem;
            this.f58646f = view;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f58644d.invoke(this.f58645e);
            View view = this.f58646f;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.announceForAccessibility(C18471y0.m46525V(context, false, this.f58645e.getText()));
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.EGDSTypeaheadKt$TypeaheadInput$2$1", m123675f = "EGDSTypeahead.kt", m123676l = {330}, m123677m = "invokeSuspend")
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$p0 */
    public static final class p0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f58647d;

        /* renamed from: e */
        public final /* synthetic */ C3143y f58648e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3514p2 f58649f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p0(C3143y c3143y, InterfaceC3514p2 interfaceC3514p2, Continuation<? super p0> continuation) {
            super(2, continuation);
            this.f58648e = c3143y;
            this.f58649f = interfaceC3514p2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new p0(this.f58648e, this.f58649f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f58647d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f58648e.m13095g();
                this.f58647d = 1;
                if (C84143y0.m264760b(100L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            InterfaceC3514p2 interfaceC3514p2 = this.f58649f;
            if (interfaceC3514p2 != null) {
                interfaceC3514p2.mo14994a();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((p0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$q */
    public static final class q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f58650d;

        /* renamed from: e */
        public final /* synthetic */ EnumC59867a f58651e;

        /* renamed from: f */
        public final /* synthetic */ String f58652f;

        /* renamed from: g */
        public final /* synthetic */ EGDSTypeaheadListItem f58653g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(int i14, EnumC59867a enumC59867a, String str, EGDSTypeaheadListItem eGDSTypeaheadListItem) {
            super(2);
            this.f58650d = i14;
            this.f58651e = enumC59867a;
            this.f58652f = str;
            this.f58653g = eGDSTypeaheadListItem;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-514472513, i14, -1, "com.expediagroup.egds.components.core.composables.ListItems.<anonymous> (EGDSTypeahead.kt:723)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(companion2, 0.0f, 1, null), C18471y0.m46527X(interfaceC3048a, 0), 0.0f, 2, null);
            int i15 = this.f58650d;
            EnumC59867a enumC59867a = this.f58651e;
            String str = this.f58652f;
            EGDSTypeaheadListItem eGDSTypeaheadListItem = this.f58653g;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String strValueOf = String.valueOf(str);
            C57372a c57372a = C57372a.f227989a;
            C18470y.m46503d(i15, enumC59867a, null, strValueOf, c57372a.m179161f(interfaceC3048a, 6), interfaceC3048a, 0, 4);
            C2049t1.m7612a(C2043r1.m7557A(companion2, C18518c.f60317a.m48225O6(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7421b(), companion.m12808k(), interfaceC3048a, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String text = eGDSTypeaheadListItem.getText();
            long jM179167l = c57372a.m179167l(interfaceC3048a, 6);
            C72522f c72522f = C72522f.f292892a;
            int i16 = C72522f.f292893b;
            C2711a4.m10603b(text, null, jM179167l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7835a.m32277c(c72522f.m228471P0(interfaceC3048a, i16), interfaceC3048a, 0), interfaceC3048a, 0, 0, 65530);
            String subtext = eGDSTypeaheadListItem.getSubtext();
            interfaceC3048a.mo12271u(-71782798);
            if (subtext != null) {
                C2711a4.m10603b(subtext, null, c57372a.m179166k(interfaceC3048a, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7835a.m32277c(c72522f.m228473Q0(interfaceC3048a, i16), interfaceC3048a, 0), interfaceC3048a, 0, 0, 65530);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$q0 */
    public static final class q0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58654d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f58655e;

        /* renamed from: f */
        public final /* synthetic */ String f58656f;

        /* renamed from: g */
        public final /* synthetic */ boolean f58657g;

        /* renamed from: h */
        public final /* synthetic */ int f58658h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q0(String str, Function1<? super String, Unit> function1, String str2, boolean z14, int i14) {
            super(2);
            this.f58654d = str;
            this.f58655e = function1;
            this.f58656f = str2;
            this.f58657g = z14;
            this.f58658h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18471y0.m46544q(this.f58654d, this.f58655e, this.f58656f, this.f58657g, interfaceC3048a, C53512x1.m167679a(this.f58658h | 1));
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTypeaheadList f58659d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTypeaheadListItem f58660e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC57374c, Unit> f58661f;

        /* renamed from: g */
        public final /* synthetic */ int f58662g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(EGDSTypeaheadList eGDSTypeaheadList, EGDSTypeaheadListItem eGDSTypeaheadListItem, C57377f c57377f, Function1<? super InterfaceC57374c, Unit> function1, int i14) {
            super(2);
            this.f58659d = eGDSTypeaheadList;
            this.f58660e = eGDSTypeaheadListItem;
            this.f58661f = function1;
            this.f58662g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18471y0.m46536i(this.f58659d, this.f58660e, null, this.f58661f, interfaceC3048a, C53512x1.m167679a(this.f58662g | 1));
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$r0 */
    public static final class r0 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final r0 f58663d = new r0();

        public r0() {
            super(1);
        }

        /* renamed from: a */
        public final void m46558a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m46558a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$s */
    public static final class s extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f58664d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(int i14) {
            super(2);
            this.f58664d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18471y0.m46537j(interfaceC3048a, C53512x1.m167679a(this.f58664d | 1));
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$s0 */
    public static final class s0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ConstraintLayoutScope f58665d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f58666e;

        /* renamed from: f */
        public final /* synthetic */ int f58667f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s0(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, int i14) {
            super(2);
            this.f58665d = constraintLayoutScope;
            this.f58666e = c3662g;
            this.f58667f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18471y0.m46545r(this.f58665d, this.f58666e, interfaceC3048a, C53512x1.m167679a(this.f58667f | 1));
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$t */
    public static final class t extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58668d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(String str) {
            super(2);
            this.f58668d = str;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1921762118, i14, -1, "com.expediagroup.egds.components.core.composables.MyLocationItem.<anonymous> (EGDSTypeahead.kt:395)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(companion, 0.0f, 1, null), C18471y0.m46527X(interfaceC3048a, 0), 0.0f, 2, null);
            String str = this.f58668d;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            AbstractC31158c abstractC31158cM48535D = C18522g.f60324a.m48535D(interfaceC3048a, C18522g.f60325b);
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            C57372a c57372a = C57372a.f227989a;
            C18470y.m46502c(abstractC31158cM48535D, enumC59867a, c57372a.m179162g(interfaceC3048a, 6), null, null, interfaceC3048a, 56, 24);
            C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48225O6(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            C2711a4.m10603b(str, null, c57372a.m179163h(interfaceC3048a, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228471P0(interfaceC3048a, C72522f.f292893b), interfaceC3048a, 0), interfaceC3048a, 0, 0, 65530);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$t0 */
    public static final class t0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58669d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f58670e;

        /* renamed from: f */
        public final /* synthetic */ String f58671f;

        /* renamed from: g */
        public final /* synthetic */ boolean f58672g;

        /* renamed from: h */
        public final /* synthetic */ int f58673h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public t0(String str, Function1<? super String, Unit> function1, String str2, boolean z14, int i14) {
            super(2);
            this.f58669d = str;
            this.f58670e = function1;
            this.f58671f = str2;
            this.f58672g = z14;
            this.f58673h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18471y0.m46546s(this.f58669d, this.f58670e, this.f58671f, this.f58672g, interfaceC3048a, C53512x1.m167679a(this.f58673h | 1));
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$u */
    public static final class u extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58674d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f58675e;

        /* renamed from: f */
        public final /* synthetic */ int f58676f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(String str, Function0<Unit> function0, int i14) {
            super(2);
            this.f58674d = str;
            this.f58675e = function0;
            this.f58676f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18471y0.m46538k(this.f58674d, this.f58675e, interfaceC3048a, C53512x1.m167679a(this.f58676f | 1));
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$u0 */
    public static final class u0 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f58677d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f58678e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u0(C3662g c3662g, C3662g c3662g2) {
            super(1);
            this.f58677d = c3662g;
            this.f58678e = c3662g2;
        }

        /* renamed from: a */
        public final void m46559a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f58677d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f58678e.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m46559a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$v */
    public static final class v extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC57374c, Unit> f58679d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTypeaheadNestedListItem f58680e;

        /* renamed from: f */
        public final /* synthetic */ View f58681f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public v(Function1<? super InterfaceC57374c, Unit> function1, EGDSTypeaheadNestedListItem eGDSTypeaheadNestedListItem, View view, C57377f c57377f) {
            super(0);
            this.f58679d = function1;
            this.f58680e = eGDSTypeaheadNestedListItem;
            this.f58681f = view;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f58679d.invoke(this.f58680e);
            View view = this.f58681f;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.announceForAccessibility(C18471y0.m46525V(context, false, this.f58680e.getText()));
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$v0 */
    public static final class v0 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f58682d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f58683e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v0(C3662g c3662g, C3662g c3662g2) {
            super(1);
            this.f58682d = c3662g;
            this.f58683e = c3662g2;
        }

        /* renamed from: a */
        public final void m46560a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f58682d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f58683e.getTop(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15787c());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m46560a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$w */
    public static final class w extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTypeaheadNestedListItem f58684d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(EGDSTypeaheadNestedListItem eGDSTypeaheadNestedListItem) {
            super(2);
            this.f58684d = eGDSTypeaheadNestedListItem;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1954777947, i14, -1, "com.expediagroup.egds.components.core.composables.NestedListItems.<anonymous>.<anonymous> (EGDSTypeahead.kt:779)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(modifierM7573h, C42759h.m134762p(c18518c.m48233P6(interfaceC3048a, i15) + C18471y0.m46527X(interfaceC3048a, 0)), 0.0f, 2, null);
            EGDSTypeaheadNestedListItem eGDSTypeaheadNestedListItem = this.f58684d;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            AbstractC31158c abstractC31158cM48546O = C18522g.f60324a.m48546O(interfaceC3048a, C18522g.f60325b);
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            C57372a c57372a = C57372a.f227989a;
            C18470y.m46502c(abstractC31158cM48546O, enumC59867a, c57372a.m179164i(interfaceC3048a, 6), null, null, interfaceC3048a, 56, 24);
            C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c.m48225O6(interfaceC3048a, i15)), interfaceC3048a, 0);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7421b(), companion.m12808k(), interfaceC3048a, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String text = eGDSTypeaheadNestedListItem.getText();
            long jM179165j = c57372a.m179165j(interfaceC3048a, 6);
            C72522f c72522f = C72522f.f292892a;
            int i16 = C72522f.f292893b;
            C2711a4.m10603b(text, null, jM179165j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7835a.m32277c(c72522f.m228471P0(interfaceC3048a, i16), interfaceC3048a, 0), interfaceC3048a, 0, 0, 65530);
            C2711a4.m10603b(eGDSTypeaheadNestedListItem.getSubtext(), null, c57372a.m179166k(interfaceC3048a, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7835a.m32277c(c72522f.m228473Q0(interfaceC3048a, i16), interfaceC3048a, 0), interfaceC3048a, 0, 0, 65530);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$w0 */
    public static final class w0 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f58685d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w0(C3662g c3662g) {
            super(1);
            this.f58685d = c3662g;
        }

        /* renamed from: a */
        public final void m46561a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f58685d.getStart(), 0.0f, 0.0f, 6, null);
            C3660f.m15635e(constrainAs, this.f58685d, 0.0f, 2, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15787c());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m46561a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$x */
    public static final class x extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTypeaheadNestedListItem f58686d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC57374c, Unit> f58687e;

        /* renamed from: f */
        public final /* synthetic */ int f58688f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public x(EGDSTypeaheadNestedListItem eGDSTypeaheadNestedListItem, C57377f c57377f, Function1<? super InterfaceC57374c, Unit> function1, int i14) {
            super(2);
            this.f58686d = eGDSTypeaheadNestedListItem;
            this.f58687e = function1;
            this.f58688f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18471y0.m46539l(this.f58686d, null, this.f58687e, interfaceC3048a, C53512x1.m167679a(this.f58688f | 1));
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$y */
    public static final class y extends Lambda implements Function1<InterfaceC57374c, Unit> {

        /* renamed from: d */
        public static final y f58689d = new y();

        public y() {
            super(1);
        }

        /* renamed from: a */
        public final void m46562a(@NotNull InterfaceC57374c it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC57374c interfaceC57374c) {
            m46562a(interfaceC57374c);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeahead.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "", "invoke", "(Landroidx/compose/foundation/lazy/x;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.y0$z */
    public static final class z extends Lambda implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f58690d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTypeaheadDefaultAttributes f58691e;

        /* renamed from: f */
        public final /* synthetic */ List<EGDSTypeaheadList> f58692f;

        /* renamed from: g */
        public final /* synthetic */ List<EGDSTypeaheadList> f58693g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC57374c, Unit> f58694h;

        /* renamed from: i */
        public final /* synthetic */ boolean f58695i;

        /* renamed from: j */
        public final /* synthetic */ String f58696j;

        /* renamed from: k */
        public final /* synthetic */ boolean f58697k;

        /* compiled from: EGDSTypeahead.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/c;", "", "invoke", "(Landroidx/compose/foundation/lazy/c;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.y0$z$a */
        public static final class a extends Lambda implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f58698d;

            /* renamed from: e */
            public final /* synthetic */ EGDSTypeaheadDefaultAttributes f58699e;

            /* renamed from: f */
            public final /* synthetic */ List<EGDSTypeaheadList> f58700f;

            /* renamed from: g */
            public final /* synthetic */ List<EGDSTypeaheadList> f58701g;

            /* renamed from: h */
            public final /* synthetic */ Function1<InterfaceC57374c, Unit> f58702h;

            /* renamed from: i */
            public final /* synthetic */ boolean f58703i;

            /* renamed from: j */
            public final /* synthetic */ String f58704j;

            /* renamed from: k */
            public final /* synthetic */ boolean f58705k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function0<Unit> function0, C57377f c57377f, EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes, List<EGDSTypeaheadList> list, List<EGDSTypeaheadList> list2, Function1<? super InterfaceC57374c, Unit> function1, boolean z14, String str, boolean z15) {
                super(3);
                this.f58698d = function0;
                this.f58699e = eGDSTypeaheadDefaultAttributes;
                this.f58700f = list;
                this.f58701g = list2;
                this.f58702h = function1;
                this.f58703i = z14;
                this.f58704j = str;
                this.f58705k = z15;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC2082c, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1810982156, i14, -1, "com.expediagroup.egds.components.core.composables.Typeahead.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EGDSTypeahead.kt:236)");
                }
                Function0<Unit> function0 = this.f58698d;
                interfaceC3048a.mo12271u(-155844602);
                if (function0 != null) {
                    C18471y0.m46538k(this.f58699e.getMyLocationLabel(), function0, interfaceC3048a, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-155839870);
                interfaceC3048a.mo12262r();
                C18471y0.m46541n(this.f58700f, this.f58701g, this.f58702h, this.f58703i, this.f58704j, this.f58699e.getEmptyResultAttributes(), null, this.f58705k, interfaceC3048a, 2097224, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public z(Function0<Unit> function0, C57377f c57377f, EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes, List<EGDSTypeaheadList> list, List<EGDSTypeaheadList> list2, Function1<? super InterfaceC57374c, Unit> function1, boolean z14, String str, boolean z15) {
            super(1);
            this.f58690d = function0;
            this.f58691e = eGDSTypeaheadDefaultAttributes;
            this.f58692f = list;
            this.f58693g = list2;
            this.f58694h = function1;
            this.f58695i = z14;
            this.f58696j = str;
            this.f58697k = z15;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            invoke2(interfaceC2252x);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1810982156, true, new a(this.f58690d, null, this.f58691e, this.f58692f, this.f58693g, this.f58694h, this.f58695i, this.f58696j, this.f58697k)), 3, null);
        }
    }

    /* renamed from: Q */
    public static final Modifier m46520Q(Modifier modifier, boolean z14, InterfaceC0016l interfaceC0016l, C3143y c3143y, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(260070237);
        if (C3049b.m12463J()) {
            C3049b.m12472S(260070237, i14, -1, "com.expediagroup.egds.components.core.composables.configureFocusRequester (EGDSTypeahead.kt:1022)");
        }
        if (z14) {
            modifier = C3144z.m13102a(FocusableKt.m6656b(modifier, true, interfaceC0016l), c3143y);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifier;
    }

    /* renamed from: R */
    public static final Modifier m46521R(ConstraintLayoutScope constraintLayoutScope, boolean z14, C3662g c3662g, C3662g c3662g2, C3662g c3662g3, InterfaceC3048a interfaceC3048a, int i14) {
        Modifier modifierM15580o;
        interfaceC3048a.mo12271u(891814789);
        if (C3049b.m12463J()) {
            C3049b.m12472S(891814789, i14, -1, "com.expediagroup.egds.components.core.composables.contentModifier (EGDSTypeahead.kt:912)");
        }
        if (m46524U(interfaceC3048a, 0) || z14) {
            interfaceC3048a.mo12271u(-1226111405);
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048a.mo12271u(-178096223);
            boolean z15 = ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(c3662g2)) || (i14 & 3072) == 2048) | ((((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12268t(c3662g3)) || (i14 & 24576) == 16384);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new v0(c3662g2, c3662g3);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            modifierM15580o = constraintLayoutScope.m15580o(modifierM7571f, c3662g, (Function1) objMo12199O);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1226354197);
            Modifier modifierM7563G = C2043r1.m7563G(Modifier.INSTANCE, null, false, 3, null);
            interfaceC3048a.mo12271u(-178103931);
            boolean z16 = ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(c3662g2)) || (i14 & 3072) == 2048) | ((((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12268t(c3662g3)) || (i14 & 24576) == 16384);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new u0(c3662g2, c3662g3);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            modifierM15580o = constraintLayoutScope.m15580o(modifierM7563G, c3662g, (Function1) objMo12199O2);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM15580o;
    }

    /* renamed from: S */
    public static final String m46522S(Resources resources, List<EGDSTypeaheadList> list) throws Resources.NotFoundException {
        List<EGDSTypeaheadList> list2 = list;
        String quantityString = resources.getQuantityString(C18376R.plurals.accessibility_typeahead_content_results_TEMPLATE, list2.size());
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return C37921a.m113653e(quantityString).m113661k("count", list2.size()).m113657b().toString();
    }

    /* renamed from: T */
    public static final Modifier m46523T(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, C3662g c3662g2, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1864141528);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1864141528, i14, -1, "com.expediagroup.egds.components.core.composables.inputTextModifier (EGDSTypeahead.kt:888)");
        }
        boolean z14 = true;
        Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, c18518c.m48209M6(interfaceC3048a, i15), 0.0f, c18518c.m48217N6(interfaceC3048a, i15), 0.0f, 10, null);
        interfaceC3048a.mo12271u(-1175908389);
        if ((((i14 & 896) ^ 384) <= 256 || !interfaceC3048a.mo12268t(c3662g2)) && (i14 & 384) != 256) {
            z14 = false;
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new w0(c3662g2);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM15206a = C3519q2.m15206a(constraintLayoutScope.m15580o(modifierM7352o, c3662g, (Function1) objMo12199O), "TypeaheadInput");
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM15206a;
    }

    /* renamed from: U */
    public static final boolean m46524U(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(528861990);
        if (C3049b.m12463J()) {
            C3049b.m12472S(528861990, i14, -1, "com.expediagroup.egds.components.core.composables.isSmallScreenSize (EGDSTypeahead.kt:564)");
        }
        boolean z14 = ((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp <= ((int) C18518c.f60317a.m48234Q(interfaceC3048a, C18518c.f60318b));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: V */
    public static final String m46525V(Context context, boolean z14, String str) {
        return z14 ? C37921a.m113651c(context, C18376R.string.accessibility_typeahead_item_selected_multi_select).m113662l("list_item", str).m113657b().toString() : C37921a.m113651c(context, C18376R.string.accessibility_typeahead_item_selected_default).m113662l("list_item", str).m113657b().toString();
    }

    /* renamed from: W */
    public static final float m46526W(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48444q4;
        interfaceC3048a.mo12271u(-264409772);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-264409772, i14, -1, "com.expediagroup.egds.components.core.composables.toolBarMinHeight (EGDSTypeahead.kt:880)");
        }
        if (m46524U(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(1073742317);
            fM48444q4 = C18518c.f60317a.m48444q4(interfaceC3048a, C18518c.f60318b);
        } else {
            interfaceC3048a.mo12271u(1073740803);
            fM48444q4 = C18518c.f60317a.m48249R6(interfaceC3048a, C18518c.f60318b);
        }
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48444q4;
    }

    /* renamed from: X */
    public static final float m46527X(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1930622155);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1930622155, i14, -1, "com.expediagroup.egds.components.core.composables.typeaheadContentInnerSpacing (EGDSTypeahead.kt:934)");
        }
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        float fM134762p = C42759h.m134762p(c18518c.m48209M6(interfaceC3048a, i15) - c18518c.m48343e(interfaceC3048a, i15));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    /* renamed from: a */
    public static final void m46528a(String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-371815184);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-371815184, i15, -1, "com.expediagroup.egds.components.core.composables.AnnounceTypeaheadShown (EGDSTypeahead.kt:971)");
            }
            View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            view.announceForAccessibility(C37921a.m113651c(view.getContext(), C18376R.string.accessibility_typeahead_open).m113662l(PillElement.JSON_PROPERTY_LABEL, str).m113657b().toString());
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(str, i14));
        }
    }

    /* renamed from: b */
    public static final void m46529b(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, String str, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-955522188);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(constraintLayoutScope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-955522188, i15, -1, "com.expediagroup.egds.components.core.composables.ClearInputButton (EGDSTypeahead.kt:576)");
            }
            if (str.length() > 0) {
                C2797q1.m11118a(function0, C3519q2.m15206a(constraintLayoutScope.m15580o(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48493w5(interfaceC3048aMo12172C, C18518c.f60318b)), c3662g, b.f58523d), "TypeaheadClearInputButton"), false, null, C18421e.f56633a.m45859a(), interfaceC3048aMo12172C, ((i15 >> 9) & 14) | 24576, 12);
                function02 = function0;
            } else {
                function02 = function0;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(constraintLayoutScope, c3662g, str, function02, i14));
        }
    }

    /* renamed from: c */
    public static final void m46530c(@NotNull List<EGDSTypeaheadList> items, @NotNull EGDSTypeaheadDefaultAttributes defaultAttributes, @NotNull Function0<Unit> onDismissRequest, Function0<Unit> function0, @NotNull Function1<? super InterfaceC57374c, Unit> onItemClick, Modifier modifier, List<EGDSTypeaheadList> list, boolean z14, boolean z15, Function1<? super String, Unit> function1, boolean z16, String str, C57377f c57377f, boolean z17, boolean z18, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) {
        boolean z19;
        boolean z24;
        InterfaceC3048a interfaceC3048a2;
        boolean z25;
        Function1<? super String, Unit> function12;
        Modifier modifier2;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(defaultAttributes, "defaultAttributes");
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1703872477);
        Modifier modifier3 = (i16 & 32) != 0 ? Modifier.INSTANCE : modifier;
        List<EGDSTypeaheadList> listM123527n = (i16 & 64) != 0 ? C41063f.m123527n() : list;
        boolean z26 = (i16 & 128) != 0 ? false : z14;
        boolean z27 = (i16 & 256) != 0 ? false : z15;
        Function1<? super String, Unit> function13 = (i16 & 512) != 0 ? d.f58543d : function1;
        boolean z28 = (i16 & 1024) != 0 ? false : z16;
        String str2 = (i16 & 2048) != 0 ? "" : str;
        C57377f c57377f2 = (i16 & 4096) != 0 ? null : c57377f;
        boolean z29 = (i16 & Segment.SIZE) != 0 ? false : z17;
        boolean z34 = (i16 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? true : z18;
        if (C3049b.m12463J()) {
            z19 = z34;
            C3049b.m12472S(1703872477, i14, i15, "com.expediagroup.egds.components.core.composables.EGDSTypehead (EGDSTypeahead.kt:134)");
        } else {
            z19 = z34;
        }
        if (z26) {
            m46528a(defaultAttributes.getAnnouncementLabel(), interfaceC3048aMo12172C, 0);
            String strM223057b = C71330i.m223057b(C18376R.string.accessibility_close_button, interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a = C3519q2.m15206a(modifier3, "EGDSTypeahead");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            if (m46524U(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(1700094847);
                C87006f.m273045c(new AbstractC7990d.f("", onDismissRequest, strM223057b, null, null, C76975c.m241308e(-1841607465, true, new e(str2, function13, defaultAttributes, z29), interfaceC3048aMo12172C, 54), false, C76975c.m241308e(1923032125, true, new f(items, defaultAttributes, listM123527n, str2, c57377f2, function0, onItemClick, z27, z28, z19), interfaceC3048aMo12172C, 54), 24, null), false, null, null, new C3632f(false, true, false, 1, (DefaultConstructorMarker) null), onDismissRequest, interfaceC3048aMo12172C, ((i14 << 9) & 458752) | 24632, 12);
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                z24 = z19;
                z25 = z29;
                function12 = function13;
                modifier2 = modifier3;
            } else {
                boolean z35 = z19;
                interfaceC3048aMo12172C.mo12271u(1701729663);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                z25 = z29;
                modifier2 = modifier3;
                String str3 = str2;
                function12 = function13;
                boolean z36 = z27;
                z24 = z35;
                str2 = str3;
                z27 = z36;
                C87005e.m273033a(new AbstractC7990d.c(false, C76975c.m241308e(-519793714, true, new g(str3, function12, defaultAttributes, z25, items, listM123527n, c57377f2, function0, onItemClick, z36, z28, z35), interfaceC3048a2, 54)), null, false, EnumC7989c.f41016f, onDismissRequest, interfaceC3048a2, ((i14 << 6) & 57344) | 3072, 6);
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12244l();
        } else {
            z24 = z19;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            z25 = z29;
            function12 = function13;
            modifier2 = modifier3;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            C57377f c57377f3 = c57377f2;
            List<EGDSTypeaheadList> list2 = listM123527n;
            Modifier modifier4 = modifier2;
            interfaceC53450i2Mo12181F.mo12535a(new h(items, defaultAttributes, onDismissRequest, function0, onItemClick, modifier4, list2, z26, z27, function12, z28, str2, c57377f3, z25, z24, i14, i15, i16));
        }
    }

    /* renamed from: d */
    public static final void m46531d(EmptyResultAttributes emptyResultAttributes, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(113199153);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(emptyResultAttributes) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(113199153, i15, -1, "com.expediagroup.egds.components.core.composables.EmptyResultFallback (EGDSTypeahead.kt:615)");
            }
            if (emptyResultAttributes != null) {
                C18470y.m46502c(C71326e.m223049c(emptyResultAttributes.getEmptyResultsIcon(), interfaceC3048aMo12172C, 0), EnumC59867a.f237979j, C57372a.f227989a.m179161f(interfaceC3048aMo12172C, 6), null, null, interfaceC3048aMo12172C, 56, 24);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                String emptyResultsMessage1 = emptyResultAttributes.getEmptyResultsMessage1();
                C33519j.Companion companion = C33519j.INSTANCE;
                EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(emptyResultsMessage1, null, false, null, null, companion.m99525a(), 30, null);
                AbstractC52077e.p pVar = AbstractC52077e.p.f208300b;
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18400a1.m45685a(companion2, eGDSTypographyAttributes, pVar, interfaceC3048aMo12172C, 454, 0);
                C18400a1.m45685a(companion2, new EGDSTypographyAttributes(emptyResultAttributes.getEmptyResultsMessage2(), null, false, null, null, companion.m99525a(), 30, null), pVar, interfaceC3048aMo12172C, 454, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(emptyResultAttributes, i14));
        }
    }

    /* renamed from: e */
    public static final void m46532e(EmptyResultAttributes emptyResultAttributes, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1227272664);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(emptyResultAttributes) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1227272664, i15, -1, "com.expediagroup.egds.components.core.composables.EmptyResultPlaceHolder (EGDSTypeahead.kt:643)");
            }
            if (emptyResultAttributes != null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18470y.m46502c(C71326e.m223049c(emptyResultAttributes.getEmptyResultsIcon(), interfaceC3048aMo12172C, 0), EnumC59867a.f237979j, C57372a.f227989a.m179161f(interfaceC3048aMo12172C, 6), null, null, interfaceC3048a2, 56, 24);
                C18400a1.m45685a(null, new EGDSTypographyAttributes(emptyResultAttributes.getEmptyResultsPlaceholder(), null, false, null, null, C33519j.INSTANCE.m99525a(), 30, null), AbstractC52077e.p.f208300b, interfaceC3048a2, 448, 1);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j(emptyResultAttributes, i14));
        }
    }

    /* renamed from: f */
    public static final void m46533f(boolean z14, EmptyResultAttributes emptyResultAttributes, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1465962236);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(emptyResultAttributes) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1465962236, i15, -1, "com.expediagroup.egds.components.core.composables.EmptyResults (EGDSTypeahead.kt:543)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(modifierM7571f, C42759h.m134762p(c18518c.m48343e(interfaceC3048aMo12172C, i16) + m46527X(interfaceC3048aMo12172C, 0)), c18518c.m48144E5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1105959695);
                m46532e(emptyResultAttributes, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1106034002);
                m46531d(emptyResultAttributes, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new k(z14, emptyResultAttributes, i14));
        }
    }

    /* renamed from: g */
    public static final void m46534g(String str, String str2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(282756717);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(282756717, i15, -1, "com.expediagroup.egds.components.core.composables.InputPlaceholder (EGDSTypeahead.kt:339)");
            }
            if (str.length() == 0) {
                TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228469O0(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(str2, C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "TypeaheadInputPlaceholder"), 0.0f, 0.0f, C18518c.f60317a.m48201L6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), C57372a.f227989a.m179159d(interfaceC3048aMo12172C, 6), 0L, null, null, null, 0L, null, null, 0L, C33529t.INSTANCE.m99604b(), false, 1, 0, null, textStyleM32277c, interfaceC3048a2, (i15 >> 3) & 14, 3120, 55288);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new l(str, str2, i14));
        }
    }

    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* renamed from: h */
    public static final void m46535h(List<EGDSTypeaheadList> list, C57377f c57377f, Function1<? super InterfaceC57374c, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        boolean z14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-739205198);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-739205198, i14, -1, "com.expediagroup.egds.components.core.composables.ListContent (EGDSTypeahead.kt:665)");
        }
        Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TypeaheadContent");
        boolean z15 = 0;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2044s c2044s = C2044s.f10280a;
        interfaceC3048aMo12172C.mo12271u(-1130510550);
        for (EGDSTypeaheadList eGDSTypeaheadList : list) {
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM241497e = C77028m.m241497e(companion2, true, m.f58635d);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, z15);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, z15);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s2 = C2044s.f10280a;
            String listTitle = eGDSTypeaheadList.getListTitle();
            interfaceC3048aMo12172C.mo12271u(-1508064669);
            if (listTitle == null) {
                z14 = z15;
            } else {
                long jM179168m = C57372a.f227989a.m179168m(interfaceC3048aMo12172C, 6);
                TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228475R0(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, z15);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                z14 = z15;
                C2711a4.m10603b(listTitle, C77028m.m241498f(C1998d1.m7349l(companion2, C42759h.m134762p(c18518c.m48343e(interfaceC3048aMo12172C, i15) + m46527X(interfaceC3048aMo12172C, z15)), c18518c.m48120B5(interfaceC3048aMo12172C, i15)), z15, n.f58637d, 1, null), jM179168m, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleM32277c, interfaceC3048a2, 0, 0, 65528);
                interfaceC3048aMo12172C = interfaceC3048a2;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1508040063);
            Iterator<T> it = eGDSTypeaheadList.m179181f().iterator();
            while (it.hasNext()) {
                m46536i(eGDSTypeaheadList, (EGDSTypeaheadListItem) it.next(), c57377f, function1, interfaceC3048aMo12172C, ((i14 << 3) & 7168) | 584);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            z15 = z14;
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new o(list, c57377f, function1, i14));
        }
    }

    /* renamed from: i */
    public static final void m46536i(EGDSTypeaheadList eGDSTypeaheadList, EGDSTypeaheadListItem eGDSTypeaheadListItem, C57377f c57377f, Function1<? super InterfaceC57374c, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1105196396);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1105196396, i14, -1, "com.expediagroup.egds.components.core.composables.ListItems (EGDSTypeahead.kt:708)");
        }
        C18429g.m45916c(null, null, false, false, false, new p(function1, eGDSTypeaheadListItem, (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k()), c57377f), C76975c.m241308e(-514472513, true, new q(eGDSTypeaheadList.getListItemIcon(), eGDSTypeaheadList.getListItemIconSize(), eGDSTypeaheadList.getListItemIconContentDescription(), eGDSTypeaheadListItem), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 31);
        Iterator<T> it = eGDSTypeaheadListItem.m179183b().iterator();
        while (it.hasNext()) {
            m46539l((EGDSTypeaheadNestedListItem) it.next(), c57377f, function1, interfaceC3048aMo12172C, ((i14 >> 3) & 896) | 64);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new r(eGDSTypeaheadList, eGDSTypeaheadListItem, c57377f, function1, i14));
        }
    }

    /* renamed from: j */
    public static final void m46537j(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(283966347);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(283966347, i14, -1, "com.expediagroup.egds.components.core.composables.LoadingContent (EGDSTypeahead.kt:598)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TypeaheadLoadingContent");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-993482991);
            for (int i15 = 0; i15 < 3; i15++) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7349l = C1998d1.m7349l(companion2, C42759h.m134762p(c18518c.m48343e(interfaceC3048aMo12172C, i16) + m46527X(interfaceC3048aMo12172C, 0)), c18518c.m48128C5(interfaceC3048aMo12172C, i16));
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C18449p0.m46231a(EnumC21643f.f74846d, null, null, interfaceC3048aMo12172C, 6, 6);
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new s(i14));
        }
    }

    /* renamed from: k */
    public static final void m46538k(String str, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1962513787);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1962513787, i15, -1, "com.expediagroup.egds.components.core.composables.MyLocationItem (EGDSTypeahead.kt:390)");
            }
            function02 = function0;
            C18429g.m45916c(C3519q2.m15206a(Modifier.INSTANCE, "TypeaheadMyLocation"), null, false, false, false, function02, C76975c.m241308e(-1921762118, true, new t(str), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 << 12) & 458752) | 1572870, 30);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new u(str, function02, i14));
        }
    }

    /* renamed from: l */
    public static final void m46539l(EGDSTypeaheadNestedListItem eGDSTypeaheadNestedListItem, C57377f c57377f, Function1<? super InterfaceC57374c, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(299681996);
        if (C3049b.m12463J()) {
            C3049b.m12472S(299681996, i14, -1, "com.expediagroup.egds.components.core.composables.NestedListItems (EGDSTypeahead.kt:766)");
        }
        View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
        Modifier.Companion companion = Modifier.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2038p1 c2038p1 = C2038p1.f10238a;
        C18429g.m45916c(null, null, false, false, false, new v(function1, eGDSTypeaheadNestedListItem, view, c57377f), C76975c.m241308e(1954777947, true, new w(eGDSTypeaheadNestedListItem), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 31);
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new x(eGDSTypeaheadNestedListItem, c57377f, function1, i14));
        }
    }

    /* renamed from: m */
    public static final void m46540m(List<EGDSTypeaheadList> list, EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes, List<EGDSTypeaheadList> list2, String str, C57377f c57377f, Function0<Unit> function0, Function1<? super InterfaceC57374c, Unit> function1, boolean z14, boolean z15, boolean z16, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1300242029);
        Function0<Unit> function02 = (i15 & 32) != 0 ? null : function0;
        Function1<? super InterfaceC57374c, Unit> function12 = (i15 & 64) != 0 ? y.f58689d : function1;
        boolean z17 = (i15 & 128) != 0 ? false : z14;
        boolean z18 = (i15 & 256) != 0 ? false : z15;
        boolean z19 = (i15 & 512) != 0 ? true : z16;
        if (C3049b.m12463J()) {
            i16 = i14;
            C3049b.m12472S(1300242029, i16, -1, "com.expediagroup.egds.components.core.composables.Typeahead (EGDSTypeahead.kt:216)");
        } else {
            i16 = i14;
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        C18469x0 c18469x0 = C18469x0.f58479a;
        Modifier modifierM7566a = C2043r1.m7566a(companion, c18469x0.m46499b(), c18469x0.m46498a());
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7566a);
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2044s c2044s = C2044s.f10280a;
        interfaceC3048aMo12172C.mo12197N(-270267587);
        interfaceC3048aMo12172C.mo12197N(-3687241);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion3.m12453a()) {
            objMo12199O = new C3673l0();
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C3673l0 c3673l0 = (C3673l0) objMo12199O;
        interfaceC3048aMo12172C.mo12197N(-3687241);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O2 == companion3.m12453a()) {
            objMo12199O2 = new ConstraintLayoutScope();
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12221Z();
        ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
        interfaceC3048aMo12172C.mo12197N(-3687241);
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O3 == companion3.m12453a()) {
            objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        }
        interfaceC3048aMo12172C.mo12221Z();
        Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
        C3297c0.m13978a(C77028m.m241498f(companion, false, new b0(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new c0(constraintLayoutScope, 0, pairM15574j.m122968b(), c57377f, eGDSTypeaheadDefaultAttributes, z17, i16, function02, list, list2, function12, z18, str, z19)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a0(list, eGDSTypeaheadDefaultAttributes, list2, str, c57377f, function02, function12, z17, z18, z19, i14, i15));
        }
    }

    /* renamed from: n */
    public static final void m46541n(List<EGDSTypeaheadList> list, List<EGDSTypeaheadList> list2, Function1<? super InterfaceC57374c, Unit> function1, boolean z14, String str, EmptyResultAttributes emptyResultAttributes, C57377f c57377f, boolean z15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(636815535);
        boolean z16 = (i15 & 8) != 0 ? false : z14;
        String str2 = (i15 & 16) != 0 ? "" : str;
        EmptyResultAttributes emptyResultAttributes2 = (i15 & 32) != 0 ? null : emptyResultAttributes;
        boolean z17 = (i15 & 128) != 0 ? true : z15;
        if (C3049b.m12463J()) {
            C3049b.m12472S(636815535, i14, -1, "com.expediagroup.egds.components.core.composables.TypeaheadContent (EGDSTypeahead.kt:489)");
        }
        if (z16) {
            interfaceC3048aMo12172C.mo12271u(-126413590);
            m46537j(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            interfaceC3048aMo12172C.mo12271u(-126311538);
            if (list.isEmpty() && list2.isEmpty()) {
                interfaceC3048aMo12172C.mo12271u(-126317862);
                m46533f(str2.length() == 0, emptyResultAttributes2, interfaceC3048aMo12172C, (i14 >> 12) & 112);
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048aMo12172C.mo12271u(-126174301);
                List<EGDSTypeaheadList> list3 = list;
                if (list3.isEmpty()) {
                    list3 = list2;
                }
                List<EGDSTypeaheadList> list4 = list3;
                int i16 = i14 & 896;
                m46535h(list4, c57377f, function1, interfaceC3048aMo12172C, i16 | 72);
                View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
                Resources resources = view.getResources();
                Intrinsics.m123812g(resources);
                view.announceForAccessibility(m46522S(resources, list4));
                if (str2.length() <= 0 || !z17) {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else {
                    interfaceC3048aMo12172C.mo12271u(1935607578);
                    boolean z18 = (((i16 ^ 384) > 256 && interfaceC3048aMo12172C.mo12268t(function1)) || (i14 & 384) == 256) | ((((57344 & i14) ^ 24576) > 16384 && interfaceC3048aMo12172C.mo12268t(str2)) || (i14 & 24576) == 16384);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (z18 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new d0(function1, str2);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    C18429g.m45916c(null, null, false, false, false, (Function0) objMo12199O, C76975c.m241308e(-1066178051, true, new e0(function1, str2), interfaceC3048aMo12172C, 54), interfaceC3048a2, 1572864, 31);
                }
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f0(list, list2, function1, z16, str2, emptyResultAttributes2, c57377f, z17, i14, i15));
        }
    }

    /* renamed from: o */
    public static final void m46542o(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, C3662g c3662g2, boolean z14, C57377f c57377f, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Modifier modifierM15580o;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1985287206);
        boolean z15 = (i15 & 4) != 0 ? false : z14;
        String str2 = (i15 & 16) != 0 ? null : str;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1985287206, i14, -1, "com.expediagroup.egds.components.core.composables.TypeaheadFooter (EGDSTypeahead.kt:834)");
        }
        interfaceC3048aMo12172C.mo12271u(-1191177045);
        if (m46524U(interfaceC3048aMo12172C, 0)) {
            modifierM15580o = constraintLayoutScope.m15580o(Modifier.INSTANCE, c3662g, i0.f58611d);
        } else {
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1191174026);
            boolean z16 = (((i14 & 896) ^ 384) > 256 && interfaceC3048aMo12172C.mo12268t(c3662g2)) || (i14 & 384) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new h0(c3662g2);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            modifierM15580o = constraintLayoutScope.m15580o(companion, c3662g, (Function1) objMo12199O);
        }
        interfaceC3048aMo12172C.mo12262r();
        C18518c c18518c = C18518c.f60317a;
        int i16 = C18518c.f60318b;
        RoundedCornerShape roundedCornerShapeM8722f = C2329e.m8722f(c18518c.m48294X3(interfaceC3048aMo12172C, i16), c18518c.m48294X3(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null);
        Modifier modifierM6777c = C1882e.m6777c(C3091s.m12877b(Modifier.INSTANCE, C18526k.f60332a.m48612e(interfaceC3048aMo12172C, C18526k.f60333b).getElevation(), roundedCornerShapeM8722f, true, 0L, 0L, 24, null), C57372a.f227989a.m179157b(interfaceC3048aMo12172C, 6), roundedCornerShapeM8722f);
        interfaceC3048aMo12172C.mo12271u(-1191151190);
        InterfaceC2006f1 interfaceC2006f1M7340c = C1998d1.m7340c(0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 1, null);
        interfaceC3048aMo12172C.mo12262r();
        InterfaceC3070c.b bVarM12807j = InterfaceC3070c.INSTANCE.m12807j();
        Modifier modifierM7573h = C2043r1.m7573h(modifierM15580o, 0.0f, 1, null);
        if (z15) {
            modifierM7573h = C1998d1.m7347j(modifierM7573h.then(modifierM6777c), interfaceC2006f1M7340c);
        }
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12807j, interfaceC3048aMo12172C, 48);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2044s c2044s = C2044s.f10280a;
        m46543p(c57377f, z15, str2, interfaceC3048aMo12172C, ((i14 >> 6) & 112) | 8 | ((i14 >> 9) & 896), 0);
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g0(constraintLayoutScope, c3662g, c3662g2, z15, c57377f, str2, i14, i15));
        }
    }

    /* renamed from: p */
    public static final void m46543p(C57377f c57377f, boolean z14, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(383891104);
        if ((i15 & 2) != 0) {
            z14 = false;
        }
        String str2 = (i15 & 4) != 0 ? null : str;
        if (C3049b.m12463J()) {
            C3049b.m12472S(383891104, i14, -1, "com.expediagroup.egds.components.core.composables.TypeaheadFooterContent (EGDSTypeahead.kt:359)");
        }
        interfaceC3048aMo12172C.mo12271u(187681956);
        if (z14) {
            int i16 = C18376R.drawable.mark__google_logo;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C18430g0.m45932a(i16, FocusableKt.m6657c(C3519q2.m15206a(C2043r1.m7574i(C1998d1.m7350m(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, 2, null), C42759h.m134762p(c18518c.m48314a2(interfaceC3048aMo12172C, i17) * C57260b.m178530c(interfaceC3048aMo12172C, 0))), "TypeaheadGoogleLogo"), true, null, 2, null), str2, interfaceC3048aMo12172C, i14 & 896, 0);
        }
        String str3 = str2;
        interfaceC3048aMo12172C.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j0(c57377f, z14, str3, i14, i15));
        }
    }

    /* renamed from: q */
    public static final void m46544q(String str, Function1<? super String, Unit> function1, String str2, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        String str3;
        int i15;
        C3143y c3143y;
        Continuation continuation;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(605972068);
        if ((i14 & 14) == 0) {
            str3 = str;
            i15 = (interfaceC3048aMo12172C.mo12268t(str3) ? 4 : 2) | i14;
        } else {
            str3 = str;
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(605972068, i15, -1, "com.expediagroup.egds.components.core.composables.TypeaheadInput (EGDSTypeahead.kt:291)");
            }
            interfaceC3048aMo12172C.mo12271u(1349899142);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y2 = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1349901008);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3514p2 interfaceC3514p2 = (InterfaceC3514p2) interfaceC3048aMo12172C.mo12231e(C3448c1.m14936q());
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O3;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O4;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                c3143y = c3143y2;
                continuation = null;
                objMo12199O5 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            } else {
                c3143y = c3143y2;
                continuation = null;
            }
            interfaceC3048aMo12172C.mo12221Z();
            Continuation continuation2 = continuation;
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O5, c3673l0, interfaceC3048aMo12172C, 4544);
            InterfaceC3321k0 interfaceC3321k0M122967a = pairM15574j.m122967a();
            Function0<Unit> function0M122968b = pairM15574j.m122968b();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7573h, false, new k0(c3673l0), 1, continuation2);
            C3143y c3143y3 = c3143y;
            C3297c0.m13978a(modifierM241498f, C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new l0(constraintLayoutScope, 6, function0M122968b, str3, i15, z14, interfaceC0016l, c3143y3, function1, str2)), interfaceC3321k0M122967a, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12221Z();
            if (z14) {
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(1349942497);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC3514p2);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new p0(c3143y3, interfaceC3514p2, continuation2);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O6, interfaceC3048aMo12172C, 70);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new q0(str, function1, str2, z14, i14));
        }
    }

    /* renamed from: r */
    public static final void m46545r(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1354477060);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(constraintLayoutScope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1354477060, i15, -1, "com.expediagroup.egds.components.core.composables.TypeaheadInputDivider (EGDSTypeahead.kt:815)");
            }
            BoxKt.m7200a(C2043r1.m7573h(C2043r1.m7574i(C1882e.m6778d(constraintLayoutScope.m15580o(Modifier.INSTANCE, c3662g, r0.f58663d), C57372a.f227989a.m179169n(interfaceC3048aMo12172C, 6), null, 2, null), C18518c.f60317a.m48241Q6(interfaceC3048aMo12172C, C18518c.f60318b)), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new s0(constraintLayoutScope, c3662g, i14));
        }
    }

    /* renamed from: s */
    public static final void m46546s(String str, Function1<? super String, Unit> function1, String str2, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        String str3;
        Function1<? super String, Unit> function12;
        String str4;
        boolean z15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1314364205);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
            str4 = str2;
            function12 = function1;
            str3 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1314364205, i15, -1, "com.expediagroup.egds.components.core.composables.TypeaheadToolbarInput (EGDSTypeahead.kt:270)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier modifierM7574i = C2043r1.m7574i(Modifier.INSTANCE, m46526W(interfaceC3048aMo12172C, 0));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            m46544q(str, function1, str2, z14, interfaceC3048aMo12172C, i15 & 8190);
            str3 = str;
            function12 = function1;
            str4 = str2;
            z15 = z14;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new t0(str3, function12, str4, z15, i14));
        }
    }
}
