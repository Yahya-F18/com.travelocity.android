package p667v9;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2797q1;
import androidx.compose.material.C2821u2;
import androidx.compose.material.C2822u3;
import androidx.compose.material.C2837x3;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3518q1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.C1525t;
import androidx.view.InterfaceC1528w;
import androidx.view.InterfaceC4149x;
import com.airbnb.android.showkase.C8594R;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC33737j0;
import kotlin.AbstractC7402n;
import kotlin.C33721b0;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33752u;
import kotlin.C33756y;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.FontWeight;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41068k;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p163d.C21023g;
import p197e2.LocaleList;
import p307i2.C33510a;
import p307i2.C33514e;
import p307i2.C33515f;
import p307i2.C33519j;
import p307i2.C33520k;
import p307i2.C33521l;
import p307i2.C33529t;
import p307i2.LineHeightStyle;
import p307i2.TextGeometricTransform;
import p307i2.TextIndent;
import p338j7.C36207i;
import p338j7.C36208j;
import p338j7.C36209k;
import p396l2.C42759h;
import p396l2.C42774w;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p636u9.C75082d;
import p636u9.EnumC75084f;
import p636u9.EnumC75085g;
import p636u9.ShowkaseBrowserColor;
import p636u9.ShowkaseBrowserComponent;
import p636u9.ShowkaseBrowserScreenMetadata;
import p636u9.ShowkaseBrowserTypography;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import p724x1.PlatformTextStyle;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;

/* compiled from: ShowkaseBrowserApp.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ak\u0010\r\u001a\u00020\f2\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00020\u00002\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0083\u0001\u0010!\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u00012\b\u0010\u0017\u001a\u0004\u0018\u00010\u00012\b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\b\u0010\u0019\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f0\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u001eH\u0003¢\u0006\u0004\b!\u0010\"\u001a?\u0010#\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u00012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0003¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b&\u0010'\u001aI\u0010(\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f0\u001a2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u001eH\u0001¢\u0006\u0004\b(\u0010)\u001a1\u0010+\u001a\u00020\f2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b+\u0010,\u001as\u0010-\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00020\u00002\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0001¢\u0006\u0004\b-\u0010.\u001a]\u0010/\u001a\u00020\u00012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00020\u00002\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00020\u00002\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0000H\u0002¢\u0006\u0004\b/\u00100\u001aw\u00102\u001a\u00020\f*\u0002012\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00020\u00002\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00020\u00002\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0000H\u0002¢\u0006\u0004\b2\u00103\u001aS\u00106\u001a\u00020\u0013*\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00002\u0016\u00104\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00002\u0016\u00105\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0000H\u0002¢\u0006\u0004\b6\u00107\u001aC\u00108\u001a\u00020\f*\u0002012\u0006\u0010\u0010\u001a\u00020\u000f2\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b8\u00109\u001aC\u0010:\u001a\u00020\f*\u0002012\u0006\u0010\u0010\u001a\u00020\u000f2\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b:\u00109\u001aC\u0010;\u001a\u00020\f*\u0002012\u0006\u0010\u0010\u001a\u00020\u000f2\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b;\u00109\u001aw\u0010<\u001a\u00020\f*\u0002012\u0006\u0010\u0010\u001a\u00020\u000f2\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00020\u00002\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b<\u0010=\u001ai\u0010@\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020?0\u00002\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00020\u00002\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00020\u0000H\u0002¢\u0006\u0004\b@\u0010A\u001a#\u0010B\u001a\u00020?*\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0000H\u0002¢\u0006\u0004\bB\u0010C\u001a%\u0010D\u001a\u00020?*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0000H\u0002¢\u0006\u0004\bD\u0010C\u001a\u001b\u0010G\u001a\u00020\f*\u00020\u000f2\u0006\u0010F\u001a\u00020EH\u0000¢\u0006\u0004\bG\u0010H\"\u0017\u0010K\u001a\u00020I8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b#\u0010J\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006L"}, m122960d2 = {"", "", "", "Lu9/b;", "groupedComponentMap", "Lu9/a;", "groupedColorsMap", "Lu9/e;", "groupedTypographyMap", "Ln0/i1;", "Lu9/c;", "showkaseBrowserScreenMetadata", "", "g", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ln0/i1;Landroidx/compose/runtime/a;I)V", "Li7/b0;", "navController", "b", "(Li7/b0;Ln0/i1;Landroidx/compose/runtime/a;I)V", "", "isSearchActive", "currentGroup", "currentComponentName", "currentComponentStyleName", "currentRoute", "searchQuery", "Lkotlin/Function1;", "searchQueryValueChange", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "onCloseSearchFieldClick", "onClearSearchField", "e", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "string", "i", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "h", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", Key.METADATA, "d", "(Ln0/i1;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", PhoneLaunchActivity.TAG, "(Li7/b0;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ln0/i1;Landroidx/compose/runtime/a;I)V", "x", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)Ljava/lang/String;", "Li7/y;", Defaults.ABLY_VERSION_PARAM, "(Li7/y;Li7/b0;Ln0/i1;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "otherCategoryMap1", "otherCategoryMap2", "u", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)Z", "p", "(Li7/y;Li7/b0;Ljava/util/Map;Ln0/i1;)V", "o", "y", "s", "(Li7/y;Li7/b0;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ln0/i1;)V", "Lu9/f;", "", "t", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;", "r", "(Ljava/util/Map;)I", "q", "Lu9/g;", "destinationScreen", "w", "(Li7/b0;Lu9/g;)V", "Ll2/h;", "F", "verticalToolbarPadding", "showkase_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v9.h */
/* loaded from: classes12.dex */
public final class C77424h {

    /* renamed from: a */
    public static final float f314590a = C42759h.m134762p(16);

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f314591d;

        /* renamed from: e */
        public final /* synthetic */ String f314592e;

        /* renamed from: f */
        public final /* synthetic */ String f314593f;

        /* renamed from: g */
        public final /* synthetic */ String f314594g;

        /* renamed from: h */
        public final /* synthetic */ String f314595h;

        /* renamed from: i */
        public final /* synthetic */ int f314596i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Modifier modifier, String str, String str2, String str3, String str4, int i14) {
            super(2);
            this.f314591d = modifier;
            this.f314592e = str;
            this.f314593f = str2;
            this.f314594g = str3;
            this.f314595h = str4;
            this.f314596i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77424h.m242887a(this.f314591d, this.f314592e, this.f314593f, this.f314594g, this.f314595h, interfaceC3048a, C53512x1.m167679a(this.f314596i | 1));
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Li7/n;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v9.h$a0 */
    public static final class a0 extends Lambda implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserComponent>> f314597d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314598e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314599f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a0(Map<String, ? extends List<ShowkaseBrowserComponent>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0) {
            super(3);
            this.f314597d = map;
            this.f314598e = interfaceC53449i1;
            this.f314599f = c33721b0;
        }

        /* renamed from: a */
        public final void m242912a(@NotNull C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1173082904, i14, -1, "com.airbnb.android.showkase.ui.componentsNavGraph.<anonymous> (ShowkaseBrowserApp.kt:463)");
            }
            C77428l.m242944i(this.f314597d, this.f314598e, this.f314599f, interfaceC3048a, 520);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m242912a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$b */
    public static final class b extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314600d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1) {
            super(1);
            this.f314600d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1 = this.f314600d;
            interfaceC53449i1.setValue(ShowkaseBrowserScreenMetadata.m235351b(interfaceC53449i1.getValue(), null, null, null, null, false, it, 31, null));
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Li7/n;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v9.h$b0 */
    public static final class b0 extends Lambda implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314601d;

        /* renamed from: e */
        public final /* synthetic */ C33721b0 f314602e;

        /* renamed from: f */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserComponent>> f314603f;

        /* renamed from: g */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserColor>> f314604g;

        /* renamed from: h */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserTypography>> f314605h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b0(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0, Map<String, ? extends List<ShowkaseBrowserComponent>> map, Map<String, ? extends List<ShowkaseBrowserColor>> map2, Map<String, ? extends List<ShowkaseBrowserTypography>> map3) {
            super(3);
            this.f314601d = interfaceC53449i1;
            this.f314602e = c33721b0;
            this.f314603f = map;
            this.f314604g = map2;
            this.f314605h = map3;
        }

        /* renamed from: a */
        public final void m242913a(@NotNull C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(141639882, i14, -1, "com.airbnb.android.showkase.ui.fullNavGraph.<anonymous> (ShowkaseBrowserApp.kt:521)");
            }
            C77425i.m242926a(this.f314601d, this.f314602e, C77424h.m242906t(this.f314603f, this.f314604g, this.f314605h), interfaceC3048a, 576);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m242913a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314606d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1) {
            super(0);
            this.f314606d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1 = this.f314606d;
            interfaceC53449i1.setValue(ShowkaseBrowserScreenMetadata.m235351b(interfaceC53449i1.getValue(), null, null, null, null, false, null, 47, null));
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Li7/n;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v9.h$c0 */
    public static final class c0 extends Lambda implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserTypography>> f314607d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314608e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314609f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c0(Map<String, ? extends List<ShowkaseBrowserTypography>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0) {
            super(3);
            this.f314607d = map;
            this.f314608e = interfaceC53449i1;
            this.f314609f = c33721b0;
        }

        /* renamed from: a */
        public final void m242914a(@NotNull C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1228707702, i14, -1, "com.airbnb.android.showkase.ui.typographyNavGraph.<anonymous> (ShowkaseBrowserApp.kt:498)");
            }
            C77433q.m242980d(this.f314607d, this.f314608e, this.f314609f, interfaceC3048a, 520);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m242914a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$d */
    public static final class d extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314610d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1) {
            super(0);
            this.f314610d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1 = this.f314610d;
            interfaceC53449i1.setValue(ShowkaseBrowserScreenMetadata.m235351b(interfaceC53449i1.getValue(), null, null, null, null, false, "", 31, null));
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Li7/n;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v9.h$d0 */
    public static final class d0 extends Lambda implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserTypography>> f314611d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314612e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314613f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d0(Map<String, ? extends List<ShowkaseBrowserTypography>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0) {
            super(3);
            this.f314611d = map;
            this.f314612e = interfaceC53449i1;
            this.f314613f = c33721b0;
        }

        /* renamed from: a */
        public final void m242915a(@NotNull C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1418525133, i14, -1, "com.airbnb.android.showkase.ui.typographyNavGraph.<anonymous> (ShowkaseBrowserApp.kt:505)");
            }
            C77434r.m242985a(this.f314611d, this.f314612e, this.f314613f, interfaceC3048a, 520);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m242915a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33721b0 f314614d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314615e;

        /* renamed from: f */
        public final /* synthetic */ int f314616f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C33721b0 c33721b0, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, int i14) {
            super(2);
            this.f314614d = c33721b0;
            this.f314615e = interfaceC53449i1;
            this.f314616f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77424h.m242888b(this.f314614d, this.f314615e, interfaceC3048a, C53512x1.m167679a(this.f314616f | 1));
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$f */
    public static final class f extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314617d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1) {
            super(0);
            this.f314617d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1 = this.f314617d;
            interfaceC53449i1.setValue(ShowkaseBrowserScreenMetadata.m235351b(interfaceC53449i1.getValue(), null, null, null, null, true, null, 47, null));
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314618d;

        /* renamed from: e */
        public final /* synthetic */ String f314619e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f314620f;

        /* renamed from: g */
        public final /* synthetic */ int f314621g;

        /* renamed from: h */
        public final /* synthetic */ int f314622h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, String str, Modifier modifier, int i14, int i15) {
            super(2);
            this.f314618d = interfaceC53449i1;
            this.f314619e = str;
            this.f314620f = modifier;
            this.f314621g = i14;
            this.f314622h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77424h.m242890d(this.f314618d, this.f314619e, this.f314620f, interfaceC3048a, C53512x1.m167679a(this.f314621g | 1), this.f314622h);
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$h */
    public static final class h extends Lambda implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f314623d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f314624e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f314625f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f314626g;

        /* renamed from: h */
        public final /* synthetic */ int f314627h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(String str, Function1<? super String, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, int i14) {
            super(3);
            this.f314623d = str;
            this.f314624e = function1;
            this.f314625f = function0;
            this.f314626g = function02;
            this.f314627h = i14;
        }

        /* renamed from: a */
        public final void m242916a(@NotNull InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1876474257, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseAppBarTitle.<anonymous> (ShowkaseBrowserApp.kt:206)");
            }
            String str = this.f314623d;
            Function1<String, Unit> function1 = this.f314624e;
            Function0<Unit> function0 = this.f314625f;
            Function0<Unit> function02 = this.f314626g;
            int i15 = this.f314627h;
            C77424h.m242894h(str, function1, function0, function02, interfaceC3048a, ((i15 >> 15) & 14) | ((i15 >> 15) & 112) | ((i15 >> 18) & 896) | ((i15 >> 18) & 7168));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m242916a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$i */
    public static final class i extends Lambda implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f314628d;

        /* renamed from: e */
        public final /* synthetic */ String f314629e;

        /* renamed from: f */
        public final /* synthetic */ String f314630f;

        /* renamed from: g */
        public final /* synthetic */ String f314631g;

        /* renamed from: h */
        public final /* synthetic */ String f314632h;

        /* renamed from: i */
        public final /* synthetic */ int f314633i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Modifier modifier, String str, String str2, String str3, String str4, int i14) {
            super(3);
            this.f314628d = modifier;
            this.f314629e = str;
            this.f314630f = str2;
            this.f314631g = str3;
            this.f314632h = str4;
            this.f314633i = i14;
        }

        /* renamed from: a */
        public final void m242917a(@NotNull InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(100975192, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseAppBarTitle.<anonymous> (ShowkaseBrowserApp.kt:217)");
            }
            Modifier modifier = this.f314628d;
            String str = this.f314629e;
            String str2 = this.f314630f;
            String str3 = this.f314631g;
            String str4 = this.f314632h;
            int i15 = this.f314633i;
            C77424h.m242887a(modifier, str, str2, str3, str4, interfaceC3048a, ((i15 >> 21) & 14) | ((i15 >> 9) & 112) | ((i15 << 3) & 896) | ((i15 << 3) & 7168) | ((i15 << 3) & 57344));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m242917a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f314634d;

        /* renamed from: e */
        public final /* synthetic */ String f314635e;

        /* renamed from: f */
        public final /* synthetic */ String f314636f;

        /* renamed from: g */
        public final /* synthetic */ String f314637g;

        /* renamed from: h */
        public final /* synthetic */ String f314638h;

        /* renamed from: i */
        public final /* synthetic */ String f314639i;

        /* renamed from: j */
        public final /* synthetic */ Function1<String, Unit> f314640j;

        /* renamed from: k */
        public final /* synthetic */ Modifier f314641k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f314642l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f314643m;

        /* renamed from: n */
        public final /* synthetic */ int f314644n;

        /* renamed from: o */
        public final /* synthetic */ int f314645o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(boolean z14, String str, String str2, String str3, String str4, String str5, Function1<? super String, Unit> function1, Modifier modifier, Function0<Unit> function0, Function0<Unit> function02, int i14, int i15) {
            super(2);
            this.f314634d = z14;
            this.f314635e = str;
            this.f314636f = str2;
            this.f314637g = str3;
            this.f314638h = str4;
            this.f314639i = str5;
            this.f314640j = function1;
            this.f314641k = modifier;
            this.f314642l = function0;
            this.f314643m = function02;
            this.f314644n = i14;
            this.f314645o = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77424h.m242891e(this.f314634d, this.f314635e, this.f314636f, this.f314637g, this.f314638h, this.f314639i, this.f314640j, this.f314641k, this.f314642l, this.f314643m, interfaceC3048a, C53512x1.m167679a(this.f314644n | 1), this.f314645o);
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$k */
    public static final class k extends Lambda implements Function1<C33756y, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33721b0 f314646d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314647e;

        /* renamed from: f */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserColor>> f314648f;

        /* renamed from: g */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserTypography>> f314649g;

        /* renamed from: h */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserComponent>> f314650h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(C33721b0 c33721b0, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, Map<String, ? extends List<ShowkaseBrowserColor>> map, Map<String, ? extends List<ShowkaseBrowserTypography>> map2, Map<String, ? extends List<ShowkaseBrowserComponent>> map3) {
            super(1);
            this.f314646d = c33721b0;
            this.f314647e = interfaceC53449i1;
            this.f314648f = map;
            this.f314649g = map2;
            this.f314650h = map3;
        }

        /* renamed from: a */
        public final void m242918a(@NotNull C33756y NavHost) {
            Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
            C77424h.m242908v(NavHost, this.f314646d, this.f314647e, this.f314648f, this.f314649g, this.f314650h);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C33756y c33756y) {
            m242918a(c33756y);
            return Unit.f159932a;
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33721b0 f314651d;

        /* renamed from: e */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserComponent>> f314652e;

        /* renamed from: f */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserColor>> f314653f;

        /* renamed from: g */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserTypography>> f314654g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314655h;

        /* renamed from: i */
        public final /* synthetic */ int f314656i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(C33721b0 c33721b0, Map<String, ? extends List<ShowkaseBrowserComponent>> map, Map<String, ? extends List<ShowkaseBrowserColor>> map2, Map<String, ? extends List<ShowkaseBrowserTypography>> map3, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, int i14) {
            super(2);
            this.f314651d = c33721b0;
            this.f314652e = map;
            this.f314653f = map2;
            this.f314654g = map3;
            this.f314655h = interfaceC53449i1;
            this.f314656i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77424h.m242892f(this.f314651d, this.f314652e, this.f314653f, this.f314654g, this.f314655h, interfaceC3048a, C53512x1.m167679a(this.f314656i | 1));
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314657d;

        /* renamed from: e */
        public final /* synthetic */ int f314658e;

        /* renamed from: f */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserComponent>> f314659f;

        /* renamed from: g */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserColor>> f314660g;

        /* renamed from: h */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserTypography>> f314661h;

        /* compiled from: ShowkaseBrowserApp.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: v9.h$m$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C33721b0 f314662d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314663e;

            /* renamed from: f */
            public final /* synthetic */ int f314664f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C33721b0 c33721b0, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, int i14) {
                super(2);
                this.f314662d = c33721b0;
                this.f314663e = interfaceC53449i1;
                this.f314664f = i14;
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
                    C3049b.m12472S(1795087183, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseBrowserApp.<anonymous>.<anonymous> (ShowkaseBrowserApp.kt:97)");
                }
                C77424h.m242888b(this.f314662d, this.f314663e, interfaceC3048a, ((this.f314664f >> 6) & 112) | 8);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: ShowkaseBrowserApp.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: v9.h$m$b */
        public static final class b extends Lambda implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C33721b0 f314665d;

            /* renamed from: e */
            public final /* synthetic */ Map<String, List<ShowkaseBrowserComponent>> f314666e;

            /* renamed from: f */
            public final /* synthetic */ Map<String, List<ShowkaseBrowserColor>> f314667f;

            /* renamed from: g */
            public final /* synthetic */ Map<String, List<ShowkaseBrowserTypography>> f314668g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314669h;

            /* renamed from: i */
            public final /* synthetic */ int f314670i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(C33721b0 c33721b0, Map<String, ? extends List<ShowkaseBrowserComponent>> map, Map<String, ? extends List<ShowkaseBrowserColor>> map2, Map<String, ? extends List<ShowkaseBrowserTypography>> map3, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, int i14) {
                super(3);
                this.f314665d = c33721b0;
                this.f314666e = map;
                this.f314667f = map2;
                this.f314668g = map3;
                this.f314669h = interfaceC53449i1;
                this.f314670i = i14;
            }

            /* renamed from: a */
            public final void m242919a(@NotNull InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1649952694, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseBrowserApp.<anonymous>.<anonymous> (ShowkaseBrowserApp.kt:100)");
                }
                Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C77418b.m242870a(), null, 2, null);
                C33721b0 c33721b0 = this.f314665d;
                Map<String, List<ShowkaseBrowserComponent>> map = this.f314666e;
                Map<String, List<ShowkaseBrowserColor>> map2 = this.f314667f;
                Map<String, List<ShowkaseBrowserTypography>> map3 = this.f314668g;
                InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1 = this.f314669h;
                int i15 = this.f314670i;
                interfaceC3048a.mo12197N(-483455358);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                interfaceC3048a.mo12197N(-1323940314);
                InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
                EnumC42771t enumC42771t = (EnumC42771t) interfaceC3048a.mo12231e(C3448c1.m14932m());
                InterfaceC3450c3 interfaceC3450c3 = (InterfaceC3450c3) interfaceC3048a.mo12231e(C3448c1.m14939t());
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13980c = C3297c0.m13980c(modifierM6778d);
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                interfaceC3048a.mo12211U();
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC42755d, companion.m14359c());
                C53451i3.m167457c(interfaceC3048aM167455a, enumC42771t, companion.m14360d());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3450c3, companion.m14364h());
                interfaceC3048a.mo12280x();
                function3M13980c.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a)), interfaceC3048a, 0);
                interfaceC3048a.mo12197N(2058660585);
                C2044s c2044s = C2044s.f10280a;
                C77424h.m242892f(c33721b0, map, map2, map3, interfaceC53449i1, interfaceC3048a, ((i15 << 3) & 57344) | 4680);
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12221Z();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
                m242919a(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, int i14, Map<String, ? extends List<ShowkaseBrowserComponent>> map, Map<String, ? extends List<ShowkaseBrowserColor>> map2, Map<String, ? extends List<ShowkaseBrowserTypography>> map3) {
            super(2);
            this.f314657d = interfaceC53449i1;
            this.f314658e = i14;
            this.f314659f = map;
            this.f314660g = map2;
            this.f314661h = map3;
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
                C3049b.m12472S(-291100876, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseBrowserApp.<anonymous> (ShowkaseBrowserApp.kt:93)");
            }
            C33721b0 c33721b0M108295e = C36208j.m108295e(new AbstractC33737j0[0], interfaceC3048a, 8);
            C2821u2.m11207a(null, null, C76975c.m241305b(interfaceC3048a, 1795087183, true, new a(c33721b0M108295e, this.f314657d, this.f314658e)), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241305b(interfaceC3048a, 1649952694, true, new b(c33721b0M108295e, this.f314659f, this.f314660g, this.f314661h, this.f314657d, this.f314658e)), interfaceC3048a, 100663680, 12582912, 130811);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserComponent>> f314671d;

        /* renamed from: e */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserColor>> f314672e;

        /* renamed from: f */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserTypography>> f314673f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314674g;

        /* renamed from: h */
        public final /* synthetic */ int f314675h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(Map<String, ? extends List<ShowkaseBrowserComponent>> map, Map<String, ? extends List<ShowkaseBrowserColor>> map2, Map<String, ? extends List<ShowkaseBrowserTypography>> map3, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, int i14) {
            super(2);
            this.f314671d = map;
            this.f314672e = map2;
            this.f314673f = map3;
            this.f314674g = interfaceC53449i1;
            this.f314675h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77424h.m242893g(this.f314671d, this.f314672e, this.f314673f, this.f314674g, interfaceC3048a, C53512x1.m167679a(this.f314675h | 1));
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$o */
    public static final class o implements InterfaceC1528w {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC4149x f314676d;

        public o(InterfaceC4149x interfaceC4149x) {
            this.f314676d = interfaceC4149x;
        }

        @Override // androidx.view.InterfaceC4149x
        @NotNull
        public AbstractC4126q getLifecycle() {
            return this.f314676d.getLifecycle();
        }

        @Override // androidx.view.InterfaceC1528w
        @NotNull
        public C1525t getOnBackPressedDispatcher() {
            return new C1525t(null, 1, null);
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f314677d;

        /* renamed from: e */
        public final /* synthetic */ int f314678e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Function0<Unit> function0, int i14) {
            super(2);
            this.f314677d = function0;
            this.f314678e = i14;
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
                C3049b.m12472S(2000616166, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseSearchField.<anonymous> (ShowkaseBrowserApp.kt:320)");
            }
            C2797q1.m11118a(this.f314677d, C3519q2.m15206a(Modifier.INSTANCE, "close_search_bar_tag"), false, null, C77421e.f314573a.m242879b(), interfaceC3048a, ((this.f314678e >> 6) & 14) | 24624, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$q */
    public static final class q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f314679d;

        /* renamed from: e */
        public final /* synthetic */ String f314680e;

        /* renamed from: f */
        public final /* synthetic */ int f314681f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Function0<Unit> function0, String str, int i14) {
            super(2);
            this.f314679d = function0;
            this.f314680e = str;
            this.f314681f = i14;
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
                C3049b.m12472S(-2125207355, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseSearchField.<anonymous> (ShowkaseBrowserApp.kt:329)");
            }
            Function0<Unit> function0 = this.f314679d;
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "clear_search_field");
            String str = this.f314680e;
            C2797q1.m11118a(function0, modifierM15206a, !(str == null || str.length() == 0), null, C77421e.f314573a.m242880c(), interfaceC3048a, ((this.f314681f >> 9) & 14) | 24624, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f314682d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f314683e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f314684f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f314685g;

        /* renamed from: h */
        public final /* synthetic */ int f314686h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(String str, Function1<? super String, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, int i14) {
            super(2);
            this.f314682d = str;
            this.f314683e = function1;
            this.f314684f = function0;
            this.f314685g = function02;
            this.f314686h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77424h.m242894h(this.f314682d, this.f314683e, this.f314684f, this.f314685g, interfaceC3048a, C53512x1.m167679a(this.f314686h | 1));
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$s */
    public static final class s extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Integer> f314687d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(InterfaceC53449i1<Integer> interfaceC53449i1) {
            super(1);
            this.f314687d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77423g.f314586a.m242886a(semantics, this.f314687d.getValue().intValue());
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$t */
    public static final class t extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Integer> f314688d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(InterfaceC53449i1<Integer> interfaceC53449i1) {
            super(1);
            this.f314688d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m242920a(@NotNull TextLayoutResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f314688d.setValue(Integer.valueOf(it.m257703n()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m242920a(textLayoutResult);
            return Unit.f159932a;
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.h$u */
    public static final class u extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f314689d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f314690e;

        /* renamed from: f */
        public final /* synthetic */ int f314691f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(String str, Modifier modifier, int i14) {
            super(2);
            this.f314689d = str;
            this.f314690e = modifier;
            this.f314691f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77424h.m242895i(this.f314689d, this.f314690e, interfaceC3048a, C53512x1.m167679a(this.f314691f | 1));
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Li7/n;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v9.h$v */
    public static final class v extends Lambda implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserColor>> f314692d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314693e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314694f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public v(Map<String, ? extends List<ShowkaseBrowserColor>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0) {
            super(3);
            this.f314692d = map;
            this.f314693e = interfaceC53449i1;
            this.f314694f = c33721b0;
        }

        /* renamed from: a */
        public final void m242921a(@NotNull C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-660398709, i14, -1, "com.airbnb.android.showkase.ui.colorsNavGraph.<anonymous> (ShowkaseBrowserApp.kt:477)");
            }
            C77433q.m242977a(this.f314692d, this.f314693e, this.f314694f, interfaceC3048a, 520);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m242921a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Li7/n;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v9.h$w */
    public static final class w extends Lambda implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserColor>> f314695d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314696e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314697f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public w(Map<String, ? extends List<ShowkaseBrowserColor>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0) {
            super(3);
            this.f314695d = map;
            this.f314696e = interfaceC53449i1;
            this.f314697f = c33721b0;
        }

        /* renamed from: a */
        public final void m242922a(@NotNull C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1878132812, i14, -1, "com.airbnb.android.showkase.ui.colorsNavGraph.<anonymous> (ShowkaseBrowserApp.kt:484)");
            }
            C77426j.m242931a(this.f314695d, this.f314696e, this.f314697f, interfaceC3048a, 520);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m242922a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Li7/n;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v9.h$x */
    public static final class x extends Lambda implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserComponent>> f314698d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314699e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314700f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public x(Map<String, ? extends List<ShowkaseBrowserComponent>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0) {
            super(3);
            this.f314698d = map;
            this.f314699e = interfaceC53449i1;
            this.f314700f = c33721b0;
        }

        /* renamed from: a */
        public final void m242923a(@NotNull C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1903329841, i14, -1, "com.airbnb.android.showkase.ui.componentsNavGraph.<anonymous> (ShowkaseBrowserApp.kt:442)");
            }
            C77433q.m242978b(this.f314698d, this.f314699e, this.f314700f, interfaceC3048a, 520);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m242923a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Li7/n;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v9.h$y */
    public static final class y extends Lambda implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserComponent>> f314701d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314702e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314703f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public y(Map<String, ? extends List<ShowkaseBrowserComponent>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0) {
            super(3);
            this.f314701d = map;
            this.f314702e = interfaceC53449i1;
            this.f314703f = c33721b0;
        }

        /* renamed from: a */
        public final void m242924a(@NotNull C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1713512410, i14, -1, "com.airbnb.android.showkase.ui.componentsNavGraph.<anonymous> (ShowkaseBrowserApp.kt:449)");
            }
            C77431o.m242971a(this.f314701d, this.f314702e, this.f314703f, interfaceC3048a, 520);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m242924a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShowkaseBrowserApp.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Li7/n;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v9.h$z */
    public static final class z extends Lambda implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserComponent>> f314704d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314705e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314706f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public z(Map<String, ? extends List<ShowkaseBrowserComponent>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0) {
            super(3);
            this.f314704d = map;
            this.f314705e = interfaceC53449i1;
            this.f314706f = c33721b0;
        }

        /* renamed from: a */
        public final void m242925a(@NotNull C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-704185991, i14, -1, "com.airbnb.android.showkase.ui.componentsNavGraph.<anonymous> (ShowkaseBrowserApp.kt:456)");
            }
            C77430n.m242960b(this.f314704d, this.f314705e, this.f314706f, interfaceC3048a, 520);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m242925a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final void m242887a(Modifier modifier, String str, String str2, String str3, String str4, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        String str5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-203770364);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 2048 : 1024;
        }
        if ((57344 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str4) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((46811 & i15) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-203770364, i15, -1, "com.airbnb.android.showkase.ui.AppBarTitle (ShowkaseBrowserApp.kt:229)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            if (Intrinsics.m123810e(str, "SHOWKASE_CATEGORIES")) {
                interfaceC3048aMo12172C.mo12197N(-979808386);
                String string = context.getString(C8594R.string.showkase_title);
                Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.string.showkase_title)");
                m242895i(string, modifier, interfaceC3048aMo12172C, (i15 << 3) & 112);
                interfaceC3048aMo12172C.mo12221Z();
            } else if (Intrinsics.m123810e(str, "COMPONENT_GROUPS")) {
                interfaceC3048aMo12172C.mo12197N(-979808224);
                String string2 = context.getString(C8594R.string.components_category);
                Intrinsics.checkNotNullExpressionValue(string2, "context.getString(R.string.components_category)");
                m242895i(string2, modifier, interfaceC3048aMo12172C, (i15 << 3) & 112);
                interfaceC3048aMo12172C.mo12221Z();
            } else if (Intrinsics.m123810e(str, "COLOR_GROUPS")) {
                interfaceC3048aMo12172C.mo12197N(-979808061);
                String string3 = context.getString(C8594R.string.colors_category);
                Intrinsics.checkNotNullExpressionValue(string3, "context.getString(R.string.colors_category)");
                m242895i(string3, modifier, interfaceC3048aMo12172C, (i15 << 3) & 112);
                interfaceC3048aMo12172C.mo12221Z();
            } else if (Intrinsics.m123810e(str, "TYPOGRAPHY_GROUPS")) {
                interfaceC3048aMo12172C.mo12197N(-979807897);
                String string4 = context.getString(C8594R.string.typography_category);
                Intrinsics.checkNotNullExpressionValue(string4, "context.getString(R.string.typography_category)");
                m242895i(string4, modifier, interfaceC3048aMo12172C, (i15 << 3) & 112);
                interfaceC3048aMo12172C.mo12221Z();
            } else if (C75082d.m235361c(str)) {
                interfaceC3048aMo12172C.mo12197N(-979807763);
                m242895i(str2 == null ? "currentGroup" : str2, modifier, interfaceC3048aMo12172C, (i15 << 3) & 112);
                interfaceC3048aMo12172C.mo12221Z();
            } else {
                if (Intrinsics.m123810e(str, "COMPONENT_STYLES")) {
                    interfaceC3048aMo12172C.mo12197N(-979807613);
                    m242895i(str3 != null ? str3 : "", modifier, interfaceC3048aMo12172C, (i15 << 3) & 112);
                    interfaceC3048aMo12172C.mo12221Z();
                } else if (Intrinsics.m123810e(str, "COMPONENT_DETAIL")) {
                    interfaceC3048aMo12172C.mo12197N(-979807463);
                    if (str4 != null) {
                        str5 = "[" + str4 + "]";
                    } else {
                        str5 = null;
                    }
                    if (str5 == null) {
                        str5 = "";
                    }
                    m242895i((str3 != null ? str3 : "") + " " + str5, modifier, interfaceC3048aMo12172C, (i15 << 3) & 112);
                    interfaceC3048aMo12172C.mo12221Z();
                } else {
                    interfaceC3048aMo12172C.mo12197N(-979807236);
                    interfaceC3048aMo12172C.mo12221Z();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new a(modifier, str, str2, str3, str4, i14));
    }

    /* renamed from: b */
    public static final void m242888b(@NotNull C33721b0 navController, @NotNull InterfaceC53449i1<ShowkaseBrowserScreenMetadata> showkaseBrowserScreenMetadata, InterfaceC3048a interfaceC3048a, int i14) {
        C33752u destination;
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(showkaseBrowserScreenMetadata, "showkaseBrowserScreenMetadata");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(990989688);
        if (C3049b.m12463J()) {
            C3049b.m12472S(990989688, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseAppBar (ShowkaseBrowserApp.kt:120)");
        }
        C33744n c33744nM242889c = m242889c(C36208j.m108294d(navController, interfaceC3048aMo12172C, 8));
        String str = (c33744nM242889c == null || (destination = c33744nM242889c.getDestination()) == null) ? null : destination.getCom.google.android.libraries.places.api.model.PlaceTypes.ROUTE java.lang.String();
        Modifier.Companion companion = Modifier.INSTANCE;
        Modifier modifierM7348k = C1998d1.m7348k(C3244y0.m13760c(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 4.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131039, null), C77422f.m242883b());
        C2008g.f fVarM7424e = C2008g.f10113a.m7424e();
        InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
        interfaceC3048aMo12172C.mo12197N(693286680);
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, cVarM12806i, interfaceC3048aMo12172C, 54);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
        EnumC42771t enumC42771t = (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m());
        InterfaceC3450c3 interfaceC3450c3 = (InterfaceC3450c3) interfaceC3048aMo12172C.mo12231e(C3448c1.m14939t());
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13980c = C3297c0.m13980c(modifierM7348k);
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        interfaceC3048aMo12172C.mo12211U();
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC42755d, companion2.m14359c());
        C53451i3.m167457c(interfaceC3048aM167455a, enumC42771t, companion2.m14360d());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3450c3, companion2.m14364h());
        interfaceC3048aMo12172C.mo12280x();
        function3M13980c.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2038p1 c2038p1 = C2038p1.f10238a;
        boolean isSearchActive = showkaseBrowserScreenMetadata.getValue().getIsSearchActive();
        String currentGroup = showkaseBrowserScreenMetadata.getValue().getCurrentGroup();
        String currentComponentName = showkaseBrowserScreenMetadata.getValue().getCurrentComponentName();
        String currentComponentStyleName = showkaseBrowserScreenMetadata.getValue().getCurrentComponentStyleName();
        String searchQuery = showkaseBrowserScreenMetadata.getValue().getSearchQuery();
        int i15 = (i14 >> 3) & 14;
        interfaceC3048aMo12172C.mo12197N(1157296644);
        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(showkaseBrowserScreenMetadata);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new b(showkaseBrowserScreenMetadata);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        Function1 function1 = (Function1) objMo12199O;
        Modifier modifierM7572g = C2043r1.m7572g(companion, 0.75f);
        interfaceC3048aMo12172C.mo12197N(1157296644);
        boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(showkaseBrowserScreenMetadata);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new c(showkaseBrowserScreenMetadata);
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12221Z();
        Function0 function0 = (Function0) objMo12199O2;
        interfaceC3048aMo12172C.mo12197N(1157296644);
        boolean zMo12268t3 = interfaceC3048aMo12172C.mo12268t(showkaseBrowserScreenMetadata);
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new d(showkaseBrowserScreenMetadata);
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        }
        interfaceC3048aMo12172C.mo12221Z();
        m242891e(isSearchActive, currentGroup, currentComponentName, currentComponentStyleName, str, searchQuery, function1, modifierM7572g, function0, (Function0) objMo12199O3, interfaceC3048aMo12172C, 12582912, 0);
        m242890d(showkaseBrowserScreenMetadata, str, C2043r1.m7572g(companion, 0.25f), interfaceC3048aMo12172C, i15 | 384, 0);
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new e(navController, showkaseBrowserScreenMetadata, i14));
    }

    /* renamed from: c */
    public static final C33744n m242889c(InterfaceC53426d3<C33744n> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: d */
    public static final void m242890d(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, String str, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-532055190);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-532055190, i16, -1, "com.airbnb.android.showkase.ui.ShowkaseAppBarActions (ShowkaseBrowserApp.kt:342)");
            }
            if (!interfaceC53449i1.getValue().getIsSearchActive() && !Intrinsics.m123810e(str, "COMPONENT_DETAIL") && !Intrinsics.m123810e(str, "SHOWKASE_CATEGORIES")) {
                Modifier modifierM15206a = C3519q2.m15206a(modifier, "SearchIcon");
                interfaceC3048aMo12172C.mo12197N(1157296644);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new f(interfaceC53449i1);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12221Z();
                C2797q1.m11118a((Function0) objMo12199O, modifierM15206a, false, null, C77421e.f314573a.m242881d(), interfaceC3048aMo12172C, 24576, 12);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new g(interfaceC53449i1, str, modifier2, i14, i15));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01e3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010c  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m242891e(boolean r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r35, androidx.compose.p019ui.Modifier r36, kotlin.jvm.functions.Function0<kotlin.Unit> r37, kotlin.jvm.functions.Function0<kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p667v9.C77424h.m242891e(boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final void m242892f(@NotNull C33721b0 navController, @NotNull Map<String, ? extends List<ShowkaseBrowserComponent>> groupedComponentMap, @NotNull Map<String, ? extends List<ShowkaseBrowserColor>> groupedColorsMap, @NotNull Map<String, ? extends List<ShowkaseBrowserTypography>> groupedTypographyMap, @NotNull InterfaceC53449i1<ShowkaseBrowserScreenMetadata> showkaseBrowserScreenMetadata, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(groupedComponentMap, "groupedComponentMap");
        Intrinsics.checkNotNullParameter(groupedColorsMap, "groupedColorsMap");
        Intrinsics.checkNotNullParameter(groupedTypographyMap, "groupedTypographyMap");
        Intrinsics.checkNotNullParameter(showkaseBrowserScreenMetadata, "showkaseBrowserScreenMetadata");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1969216089);
        if (C3049b.m12463J()) {
            i15 = i14;
            C3049b.m12472S(-1969216089, i15, -1, "com.airbnb.android.showkase.ui.ShowkaseBodyContent (ShowkaseBrowserApp.kt:367)");
        } else {
            i15 = i14;
        }
        C36209k.m108300b(navController, m242910x(groupedColorsMap, groupedTypographyMap, groupedComponentMap), null, null, new k(navController, showkaseBrowserScreenMetadata, groupedColorsMap, groupedTypographyMap, groupedComponentMap), interfaceC3048aMo12172C, 8, 12);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new l(navController, groupedComponentMap, groupedColorsMap, groupedTypographyMap, showkaseBrowserScreenMetadata, i15));
    }

    @SuppressLint({"UnusedMaterialScaffoldPaddingParameter"})
    /* renamed from: g */
    public static final void m242893g(@NotNull Map<String, ? extends List<ShowkaseBrowserComponent>> groupedComponentMap, @NotNull Map<String, ? extends List<ShowkaseBrowserColor>> groupedColorsMap, @NotNull Map<String, ? extends List<ShowkaseBrowserTypography>> groupedTypographyMap, @NotNull InterfaceC53449i1<ShowkaseBrowserScreenMetadata> showkaseBrowserScreenMetadata, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(groupedComponentMap, "groupedComponentMap");
        Intrinsics.checkNotNullParameter(groupedColorsMap, "groupedColorsMap");
        Intrinsics.checkNotNullParameter(groupedTypographyMap, "groupedTypographyMap");
        Intrinsics.checkNotNullParameter(showkaseBrowserScreenMetadata, "showkaseBrowserScreenMetadata");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2126429196);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2126429196, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseBrowserApp (ShowkaseBrowserApp.kt:69)");
        }
        Configuration configuration = new Configuration((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f()));
        configuration.uiMode = 16;
        InterfaceC4149x interfaceC4149x = (InterfaceC4149x) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
        interfaceC3048aMo12172C.mo12197N(-492369756);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new o(interfaceC4149x);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C53482q.m167586b(new C53504v1[]{AndroidCompositionLocals_androidKt.m14819f().m167645d(configuration), C3518q1.m15205a().m167645d(Boolean.TRUE), C21023g.f72524a.m61617b((o) objMo12199O)}, C76975c.m241305b(interfaceC3048aMo12172C, -291100876, true, new m(showkaseBrowserScreenMetadata, i14, groupedComponentMap, groupedColorsMap, groupedTypographyMap)), interfaceC3048aMo12172C, 56);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new n(groupedComponentMap, groupedColorsMap, groupedTypographyMap, showkaseBrowserScreenMetadata, i14));
    }

    /* renamed from: h */
    public static final void m242894h(String str, @NotNull Function1<? super String, Unit> searchQueryValueChange, @NotNull Function0<Unit> onCloseSearchFieldClick, @NotNull Function0<Unit> onClearSearchField, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(searchQueryValueChange, "searchQueryValueChange");
        Intrinsics.checkNotNullParameter(onCloseSearchFieldClick, "onCloseSearchFieldClick");
        Intrinsics.checkNotNullParameter(onClearSearchField, "onClearSearchField");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1908680628);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(searchQueryValueChange) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCloseSearchFieldClick) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClearSearchField) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1908680628, i15, -1, "com.airbnb.android.showkase.ui.ShowkaseSearchField (ShowkaseBrowserApp.kt:298)");
            }
            String str2 = str == null ? "" : str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            int i16 = i15;
            String str3 = str2;
            C2837x3.m11312b(str3, searchQueryValueChange, C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "SearchTextField"), 0.0f, 1, null), false, false, new TextStyle(Color.INSTANCE.m13131a(), C42774w.m134876f(18), FontWeight.INSTANCE.m31081g(), (C7423y) null, (C7424z) null, AbstractC7402n.INSTANCE.m31124a(), (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (C33519j) null, (C33521l) null, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, (C33515f) null, (C33514e) null, 4194264, (DefaultConstructorMarker) null), C77421e.f314573a.m242878a(), null, C76975c.m241305b(interfaceC3048a2, 2000616166, true, new p(onCloseSearchFieldClick, i16)), C76975c.m241305b(interfaceC3048a2, -2125207355, true, new q(onClearSearchField, str, i16)), false, null, null, null, false, 0, 0, null, null, C2822u3.f15624a.m11227g(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, interfaceC3048a2, 0, 0, 48, 2097151), interfaceC3048a2, (i16 & 112) | 907542912, 0, 523416);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new r(str, searchQueryValueChange, onCloseSearchFieldClick, onClearSearchField, i14));
    }

    /* renamed from: i */
    public static final void m242895i(@NotNull String string, @NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(437228438);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(string) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(437228438, i15, -1, "com.airbnb.android.showkase.ui.ToolbarTitle (ShowkaseBrowserApp.kt:269)");
            }
            interfaceC3048aMo12172C.mo12197N(-492369756);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, 0.0f, f314590a, 1, null);
            interfaceC3048aMo12172C.mo12197N(1157296644);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new s(interfaceC53449i1);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Modifier modifierThen = modifier.then(C77028m.m241498f(modifierM7350m, false, (Function1) objMo12199O2, 1, null));
            TextStyle textStyle = new TextStyle(0L, C42774w.m134876f(20), FontWeight.INSTANCE.m31075a(), (C7423y) null, (C7424z) null, AbstractC7402n.INSTANCE.m31125b(), (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (C33519j) null, (C33521l) null, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, (C33515f) null, (C33514e) null, 4194265, (DefaultConstructorMarker) null);
            int iM99604b = C33529t.INSTANCE.m99604b();
            interfaceC3048aMo12172C.mo12197N(1157296644);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new t(interfaceC53449i1);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(string, modifierThen, 0L, 0L, null, null, null, 0L, null, null, 0L, iM99604b, false, 3, 0, (Function1) objMo12199O3, textStyle, interfaceC3048a2, i15 & 14, 3120, 22524);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new u(string, modifier, i14));
    }

    /* renamed from: o */
    public static final void m242901o(C33756y c33756y, C33721b0 c33721b0, Map<String, ? extends List<ShowkaseBrowserColor>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1) {
        C36207i.m108290b(c33756y, "COLOR_GROUPS", null, null, C76975c.m241306c(-660398709, true, new v(map, interfaceC53449i1, c33721b0)), 6, null);
        C36207i.m108290b(c33756y, "COLORS_IN_A_GROUP", null, null, C76975c.m241306c(-1878132812, true, new w(map, interfaceC53449i1, c33721b0)), 6, null);
    }

    /* renamed from: p */
    public static final void m242902p(C33756y c33756y, C33721b0 c33721b0, Map<String, ? extends List<ShowkaseBrowserComponent>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1) {
        C36207i.m108290b(c33756y, "COMPONENT_GROUPS", null, null, C76975c.m241306c(1903329841, true, new x(map, interfaceC53449i1, c33721b0)), 6, null);
        C36207i.m108290b(c33756y, "COMPONENTS_IN_A_GROUP", null, null, C76975c.m241306c(1713512410, true, new y(map, interfaceC53449i1, c33721b0)), 6, null);
        C36207i.m108290b(c33756y, "COMPONENT_STYLES", null, null, C76975c.m241306c(-704185991, true, new z(map, interfaceC53449i1, c33721b0)), 6, null);
        C36207i.m108290b(c33756y, "COMPONENT_DETAIL", null, null, C76975c.m241306c(1173082904, true, new a0(map, interfaceC53449i1, c33721b0)), 6, null);
    }

    /* renamed from: q */
    public static final int m242903q(Map<String, ? extends List<ShowkaseBrowserComponent>> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, ? extends List<ShowkaseBrowserComponent>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            List<ShowkaseBrowserComponent> value = it.next().getValue();
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : value) {
                ShowkaseBrowserComponent showkaseBrowserComponent = (ShowkaseBrowserComponent) obj;
                if (hashSet.add(showkaseBrowserComponent.getGroup() + "_" + showkaseBrowserComponent.getComponentName())) {
                    arrayList2.add(obj);
                }
            }
            C41068k.m123544E(arrayList, arrayList2);
        }
        return arrayList.size();
    }

    /* renamed from: r */
    public static final int m242904r(Map<String, ? extends List<?>> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, ? extends List<?>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, it.next().getValue());
        }
        return arrayList.size();
    }

    /* renamed from: s */
    public static final void m242905s(C33756y c33756y, C33721b0 c33721b0, Map<String, ? extends List<ShowkaseBrowserComponent>> map, Map<String, ? extends List<ShowkaseBrowserColor>> map2, Map<String, ? extends List<ShowkaseBrowserTypography>> map3, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1) {
        C36207i.m108290b(c33756y, "SHOWKASE_CATEGORIES", null, null, C76975c.m241306c(141639882, true, new b0(interfaceC53449i1, c33721b0, map, map2, map3)), 6, null);
        m242902p(c33756y, c33721b0, map, interfaceC53449i1);
        m242901o(c33756y, c33721b0, map2, interfaceC53449i1);
        m242911y(c33756y, c33721b0, map3, interfaceC53449i1);
    }

    /* renamed from: t */
    public static final Map<EnumC75084f, Integer> m242906t(Map<String, ? extends List<ShowkaseBrowserComponent>> map, Map<String, ? extends List<ShowkaseBrowserColor>> map2, Map<String, ? extends List<ShowkaseBrowserTypography>> map3) {
        return C41077t.m123594n(TuplesKt.m122991a(EnumC75084f.COMPONENTS, Integer.valueOf(m242903q(map))), TuplesKt.m122991a(EnumC75084f.COLORS, Integer.valueOf(m242904r(map2))), TuplesKt.m122991a(EnumC75084f.TYPOGRAPHY, Integer.valueOf(m242904r(map3))));
    }

    /* renamed from: u */
    public static final boolean m242907u(Map<String, ? extends List<?>> map, Map<String, ? extends List<?>> map2, Map<String, ? extends List<?>> map3) {
        return !map.values().isEmpty() && map2.isEmpty() && map3.isEmpty();
    }

    /* renamed from: v */
    public static final void m242908v(C33756y c33756y, C33721b0 c33721b0, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, Map<String, ? extends List<ShowkaseBrowserColor>> map, Map<String, ? extends List<ShowkaseBrowserTypography>> map2, Map<String, ? extends List<ShowkaseBrowserComponent>> map3) {
        if (m242907u(map3, map, map2)) {
            m242902p(c33756y, c33721b0, map3, interfaceC53449i1);
            return;
        }
        if (m242907u(map, map2, map3)) {
            m242901o(c33756y, c33721b0, map, interfaceC53449i1);
        } else if (m242907u(map2, map, map3)) {
            m242911y(c33756y, c33721b0, map2, interfaceC53449i1);
        } else {
            m242905s(c33756y, c33721b0, map3, map, map2, interfaceC53449i1);
        }
    }

    /* renamed from: w */
    public static final void m242909w(@NotNull C33721b0 c33721b0, @NotNull EnumC75085g destinationScreen) {
        Intrinsics.checkNotNullParameter(c33721b0, "<this>");
        Intrinsics.checkNotNullParameter(destinationScreen, "destinationScreen");
        C33747p.m100233b0(c33721b0, destinationScreen.name(), null, null, 6, null);
    }

    /* renamed from: x */
    public static final String m242910x(Map<String, ? extends List<ShowkaseBrowserColor>> map, Map<String, ? extends List<ShowkaseBrowserTypography>> map2, Map<String, ? extends List<ShowkaseBrowserComponent>> map3) {
        return m242907u(map3, map, map2) ? "COMPONENT_GROUPS" : m242907u(map, map2, map3) ? "COLOR_GROUPS" : m242907u(map2, map, map3) ? "TYPOGRAPHY_GROUPS" : "SHOWKASE_CATEGORIES";
    }

    /* renamed from: y */
    public static final void m242911y(C33756y c33756y, C33721b0 c33721b0, Map<String, ? extends List<ShowkaseBrowserTypography>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1) {
        C36207i.m108290b(c33756y, "TYPOGRAPHY_GROUPS", null, null, C76975c.m241306c(-1228707702, true, new c0(map, interfaceC53449i1, c33721b0)), 6, null);
        C36207i.m108290b(c33756y, "TYPOGRAPHY_IN_A_GROUP", null, null, C76975c.m241306c(-1418525133, true, new d0(map, interfaceC53449i1, c33721b0)), 6, null);
    }
}
