package com.expediagroup.egds.components.core.composables;

import android.content.res.Resources;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import db3.C21585p;
import db3.EGDSColorTheme;
import io.ably.lib.transport.Defaults;
import jb3.C36377f;
import jb3.C36378g;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import la3.C43339d;
import ob3.C57259a;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.TextStyle;
import uc3.AbstractC75457i;
import uc3.AbstractC75458j;
import uc3.EGDSListAttributes;
import uc3.EGDSListIconItem;
import uc3.EGDSListItem;
import uc3.EGDSListItemComposable;
import uc3.EGDSListItemList;
import uc3.EGDSListItemView;
import uc3.InterfaceC75450b;

/* compiled from: EGDSList.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\t\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a3\u0010\u0011\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0016\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a/\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a?\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u000f\u0010\u001e\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a?\u0010&\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020 2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010(\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u000bH\u0003¢\u0006\u0004\b(\u0010)\u001a'\u0010*\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u000bH\u0003¢\u0006\u0004\b*\u0010+\u001a?\u0010-\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020,2\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b-\u0010.\u001a\u001f\u0010/\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020,H\u0003¢\u0006\u0004\b/\u00100\u001a\u000f\u00102\u001a\u000201H\u0001¢\u0006\u0004\b2\u00103\u001a.\u0010:\u001a\u00020\u0002*\u00020\u00022\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0002ø\u0001\u0000¢\u0006\u0004\b:\u0010;\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006<"}, m122960d2 = {"Luc3/a;", C20314k.a.f69536h, "Landroidx/compose/ui/Modifier;", "modifier", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luc3/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "traversalIndex", "b", "(Luc3/a;Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/a;II)V", "Luc3/i;", "listSize", "Luc3/j;", "listStyle", "e", "(Luc3/i;Luc3/j;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "d", "(Luc3/i;Luc3/j;Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/a;II)V", "", "Luc3/b;", "item", Defaults.ABLY_VERSION_PARAM, "(ILuc3/b;)I", "position", "j", "(Luc3/b;Luc3/j;Luc3/i;ILandroidx/compose/runtime/a;I)V", "nonNestedItemCount", "i", "(Luc3/b;Luc3/i;IILuc3/j;FLandroidx/compose/runtime/a;I)V", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;I)V", "Luc3/d;", "size", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "itemCount", "", "styleTestTag", "k", "(Luc3/d;Luc3/i;IILjava/lang/String;FLandroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luc3/b;Luc3/i;Landroidx/compose/runtime/a;I)V", "l", "(ILuc3/b;Luc3/i;Landroidx/compose/runtime/a;I)V", "Luc3/c;", "h", "(Luc3/i;ILuc3/c;ILjava/lang/String;FLandroidx/compose/runtime/a;I)V", "g", "(Luc3/i;Luc3/c;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/graphics/Color;", "w", "(Landroidx/compose/runtime/a;I)J", "Ll2/v;", "labelLineHeight", "Ll2/h;", "iconSizing", "Ll2/d;", "density", "u", "(Landroidx/compose/ui/Modifier;JFLl2/d;)Landroidx/compose/ui/Modifier;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.c0 */
/* loaded from: classes7.dex */
public final class C18412c0 {

    /* compiled from: EGDSList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.c0$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final a f56454d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241666u0(clearAndSetSemantics, "listBullet");
        }
    }

    /* compiled from: EGDSList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.c0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC75450b f56455d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC75457i f56456e;

        /* renamed from: f */
        public final /* synthetic */ int f56457f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC75450b interfaceC75450b, AbstractC75457i abstractC75457i, int i14) {
            super(2);
            this.f56455d = interfaceC75450b;
            this.f56456e = abstractC75457i;
            this.f56457f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18412c0.m45795a(this.f56455d, this.f56456e, interfaceC3048a, C53512x1.m167679a(this.f56457f | 1));
        }
    }

    /* compiled from: EGDSList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.c0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSListAttributes f56458d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f56459e;

        /* renamed from: f */
        public final /* synthetic */ int f56460f;

        /* renamed from: g */
        public final /* synthetic */ int f56461g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(EGDSListAttributes eGDSListAttributes, Modifier modifier, int i14, int i15) {
            super(2);
            this.f56458d = eGDSListAttributes;
            this.f56459e = modifier;
            this.f56460f = i14;
            this.f56461g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C18412c0.m45797c(this.f56458d, this.f56459e, interfaceC3048a, C53512x1.m167679a(this.f56460f | 1), this.f56461g);
        }
    }

    /* compiled from: EGDSList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.c0$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSListAttributes f56462d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f56463e;

        /* renamed from: f */
        public final /* synthetic */ float f56464f;

        /* renamed from: g */
        public final /* synthetic */ int f56465g;

        /* renamed from: h */
        public final /* synthetic */ int f56466h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(EGDSListAttributes eGDSListAttributes, Modifier modifier, float f14, int i14, int i15) {
            super(2);
            this.f56462d = eGDSListAttributes;
            this.f56463e = modifier;
            this.f56464f = f14;
            this.f56465g = i14;
            this.f56466h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C18412c0.m45796b(this.f56462d, this.f56463e, this.f56464f, interfaceC3048a, C53512x1.m167679a(this.f56465g | 1), this.f56466h);
        }
    }

    /* compiled from: EGDSList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.c0$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC75457i f56467d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC75458j f56468e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f56469f;

        /* renamed from: g */
        public final /* synthetic */ int f56470g;

        /* renamed from: h */
        public final /* synthetic */ int f56471h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC75457i abstractC75457i, AbstractC75458j abstractC75458j, Modifier modifier, int i14, int i15) {
            super(2);
            this.f56467d = abstractC75457i;
            this.f56468e = abstractC75458j;
            this.f56469f = modifier;
            this.f56470g = i14;
            this.f56471h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C18412c0.m45799e(this.f56467d, this.f56468e, this.f56469f, interfaceC3048a, C53512x1.m167679a(this.f56470g | 1), this.f56471h);
        }
    }

    /* compiled from: EGDSList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.c0$f */
    public static final class f extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f56472d;

        /* renamed from: e */
        public final /* synthetic */ String f56473e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(float f14, String str) {
            super(1);
            this.f56472d = f14;
            this.f56473e = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            C77035t.m241600E0(semantics, this.f56472d);
            C77035t.m241632d0(semantics, this.f56473e);
        }
    }

    /* compiled from: EGDSList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.c0$g */
    public static final class g extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f56474d;

        /* renamed from: e */
        public final /* synthetic */ String f56475e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(float f14, String str) {
            super(1);
            this.f56474d = f14;
            this.f56475e = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241600E0(semantics, this.f56474d);
            C77035t.m241632d0(semantics, this.f56475e);
        }
    }

    /* compiled from: EGDSList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.c0$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC75457i f56476d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC75458j f56477e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f56478f;

        /* renamed from: g */
        public final /* synthetic */ float f56479g;

        /* renamed from: h */
        public final /* synthetic */ int f56480h;

        /* renamed from: i */
        public final /* synthetic */ int f56481i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(AbstractC75457i abstractC75457i, AbstractC75458j abstractC75458j, Modifier modifier, float f14, int i14, int i15) {
            super(2);
            this.f56476d = abstractC75457i;
            this.f56477e = abstractC75458j;
            this.f56478f = modifier;
            this.f56479g = f14;
            this.f56480h = i14;
            this.f56481i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C18412c0.m45798d(this.f56476d, this.f56477e, this.f56478f, this.f56479g, interfaceC3048a, C53512x1.m167679a(this.f56480h | 1), this.f56481i);
        }
    }

    /* compiled from: EGDSList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.c0$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f56482d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i14) {
            super(2);
            this.f56482d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18412c0.m45800f(interfaceC3048a, C53512x1.m167679a(this.f56482d | 1));
        }
    }

    /* compiled from: EGDSList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.c0$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC75457i f56483d;

        /* renamed from: e */
        public final /* synthetic */ EGDSListIconItem f56484e;

        /* renamed from: f */
        public final /* synthetic */ int f56485f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(AbstractC75457i abstractC75457i, EGDSListIconItem eGDSListIconItem, int i14) {
            super(2);
            this.f56483d = abstractC75457i;
            this.f56484e = eGDSListIconItem;
            this.f56485f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18412c0.m45801g(this.f56483d, this.f56484e, interfaceC3048a, C53512x1.m167679a(this.f56485f | 1));
        }
    }

    /* compiled from: EGDSList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.c0$k */
    public static final class k extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f56486d;

        /* renamed from: e */
        public final /* synthetic */ String f56487e;

        /* renamed from: f */
        public final /* synthetic */ EGDSListIconItem f56488f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(float f14, String str, EGDSListIconItem eGDSListIconItem) {
            super(1);
            this.f56486d = f14;
            this.f56487e = str;
            this.f56488f = eGDSListIconItem;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241600E0(semantics, this.f56486d);
            C77035t.m241632d0(semantics, this.f56487e + " " + this.f56488f.getText());
        }
    }

    /* compiled from: EGDSList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.c0$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC75457i f56489d;

        /* renamed from: e */
        public final /* synthetic */ int f56490e;

        /* renamed from: f */
        public final /* synthetic */ EGDSListIconItem f56491f;

        /* renamed from: g */
        public final /* synthetic */ int f56492g;

        /* renamed from: h */
        public final /* synthetic */ String f56493h;

        /* renamed from: i */
        public final /* synthetic */ float f56494i;

        /* renamed from: j */
        public final /* synthetic */ int f56495j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(AbstractC75457i abstractC75457i, int i14, EGDSListIconItem eGDSListIconItem, int i15, String str, float f14, int i16) {
            super(2);
            this.f56489d = abstractC75457i;
            this.f56490e = i14;
            this.f56491f = eGDSListIconItem;
            this.f56492g = i15;
            this.f56493h = str;
            this.f56494i = f14;
            this.f56495j = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18412c0.m45802h(this.f56489d, this.f56490e, this.f56491f, this.f56492g, this.f56493h, this.f56494i, interfaceC3048a, C53512x1.m167679a(this.f56495j | 1));
        }
    }

    /* compiled from: EGDSList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.c0$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC75450b f56496d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC75457i f56497e;

        /* renamed from: f */
        public final /* synthetic */ int f56498f;

        /* renamed from: g */
        public final /* synthetic */ int f56499g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC75458j f56500h;

        /* renamed from: i */
        public final /* synthetic */ float f56501i;

        /* renamed from: j */
        public final /* synthetic */ int f56502j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(InterfaceC75450b interfaceC75450b, AbstractC75457i abstractC75457i, int i14, int i15, AbstractC75458j abstractC75458j, float f14, int i16) {
            super(2);
            this.f56496d = interfaceC75450b;
            this.f56497e = abstractC75457i;
            this.f56498f = i14;
            this.f56499g = i15;
            this.f56500h = abstractC75458j;
            this.f56501i = f14;
            this.f56502j = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C18412c0.m45803i(this.f56496d, this.f56497e, this.f56498f, this.f56499g, this.f56500h, this.f56501i, interfaceC3048a, C53512x1.m167679a(this.f56502j | 1));
        }
    }

    /* compiled from: EGDSList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.c0$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC75450b f56503d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC75458j f56504e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC75457i f56505f;

        /* renamed from: g */
        public final /* synthetic */ int f56506g;

        /* renamed from: h */
        public final /* synthetic */ int f56507h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(InterfaceC75450b interfaceC75450b, AbstractC75458j abstractC75458j, AbstractC75457i abstractC75457i, int i14, int i15) {
            super(2);
            this.f56503d = interfaceC75450b;
            this.f56504e = abstractC75458j;
            this.f56505f = abstractC75457i;
            this.f56506g = i14;
            this.f56507h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18412c0.m45804j(this.f56503d, this.f56504e, this.f56505f, this.f56506g, interfaceC3048a, C53512x1.m167679a(this.f56507h | 1));
        }
    }

    /* compiled from: EGDSList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.c0$o */
    public static final class o extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f56508d;

        /* renamed from: e */
        public final /* synthetic */ String f56509e;

        /* renamed from: f */
        public final /* synthetic */ EGDSListItem f56510f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(float f14, String str, EGDSListItem eGDSListItem) {
            super(1);
            this.f56508d = f14;
            this.f56509e = str;
            this.f56510f = eGDSListItem;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241600E0(semantics, this.f56508d);
            C77035t.m241632d0(semantics, this.f56509e + " " + this.f56510f.getText());
        }
    }

    /* compiled from: EGDSList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.c0$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSListItem f56511d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC75457i f56512e;

        /* renamed from: f */
        public final /* synthetic */ int f56513f;

        /* renamed from: g */
        public final /* synthetic */ int f56514g;

        /* renamed from: h */
        public final /* synthetic */ String f56515h;

        /* renamed from: i */
        public final /* synthetic */ float f56516i;

        /* renamed from: j */
        public final /* synthetic */ int f56517j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(EGDSListItem eGDSListItem, AbstractC75457i abstractC75457i, int i14, int i15, String str, float f14, int i16) {
            super(2);
            this.f56511d = eGDSListItem;
            this.f56512e = abstractC75457i;
            this.f56513f = i14;
            this.f56514g = i15;
            this.f56515h = str;
            this.f56516i = f14;
            this.f56517j = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18412c0.m45805k(this.f56511d, this.f56512e, this.f56513f, this.f56514g, this.f56515h, this.f56516i, interfaceC3048a, C53512x1.m167679a(this.f56517j | 1));
        }
    }

    /* compiled from: EGDSList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.c0$q */
    public static final class q extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final q f56518d = new q();

        public q() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241666u0(clearAndSetSemantics, "listNumber");
        }
    }

    /* compiled from: EGDSList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.c0$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f56519d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC75450b f56520e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC75457i f56521f;

        /* renamed from: g */
        public final /* synthetic */ int f56522g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(int i14, InterfaceC75450b interfaceC75450b, AbstractC75457i abstractC75457i, int i15) {
            super(2);
            this.f56519d = i14;
            this.f56520e = interfaceC75450b;
            this.f56521f = abstractC75457i;
            this.f56522g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18412c0.m45806l(this.f56519d, this.f56520e, this.f56521f, interfaceC3048a, C53512x1.m167679a(this.f56522g | 1));
        }
    }

    /* renamed from: a */
    public static final void m45795a(InterfaceC75450b interfaceC75450b, AbstractC75457i abstractC75457i, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        long jM45817w;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(202702939);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC75450b) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC75457i) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(202702939, i15, -1, "com.expediagroup.egds.components.core.composables.BulletPoint (EGDSList.kt:288)");
            }
            if (interfaceC75450b instanceof EGDSListItem) {
                interfaceC3048aMo12172C.mo12271u(1694593517);
                jM45817w = ((EGDSListItem) interfaceC75450b).getItemStyle().m236619b(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1694594266);
                jM45817w = m45817w(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            int i16 = (i15 >> 3) & 14;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b("•", FocusableKt.m6657c(C77028m.m241495c(C2043r1.m7557A(C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null), abstractC75457i.m236625e(interfaceC3048aMo12172C, i16)), a.f56454d), false, null, 2, null), jM45817w, 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0L, 0, false, 0, 0, null, C7835a.m32277c(abstractC75457i.m236621a(interfaceC3048aMo12172C, i16), interfaceC3048aMo12172C, 0), interfaceC3048a2, 6, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(interfaceC75450b, abstractC75457i, i14));
        }
    }

    /* renamed from: b */
    public static final void m45796b(@NotNull EGDSListAttributes attributes, Modifier modifier, float f14, InterfaceC3048a interfaceC3048a, int i14, int i15) throws Resources.NotFoundException {
        int i16;
        float f15;
        Modifier modifier2;
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2021512227);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(attributes) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f14) ? 256 : 128;
        }
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            f15 = f14;
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(2021512227, i16, -1, "com.expediagroup.egds.components.core.composables.EGDSList (EGDSList.kt:76)");
            }
            m45798d(attributes.getListSize(), attributes.getListStyle(), modifier3, f14, interfaceC3048aMo12172C, (i16 << 3) & 8064, 0);
            f15 = f14;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(attributes, modifier2, f15, i14, i15));
        }
    }

    /* renamed from: c */
    public static final void m45797c(@NotNull EGDSListAttributes attributes, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) throws Resources.NotFoundException {
        int i16;
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1920396269);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(attributes) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1920396269, i16, -1, "com.expediagroup.egds.components.core.composables.EGDSList (EGDSList.kt:62)");
            }
            m45798d(attributes.getListSize(), attributes.getListStyle(), modifier2, 0.0f, interfaceC3048aMo12172C, ((i16 << 3) & 896) | 3072, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(attributes, modifier, i14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d7  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45798d(@org.jetbrains.annotations.NotNull uc3.AbstractC75457i r20, @org.jetbrains.annotations.NotNull uc3.AbstractC75458j r21, androidx.compose.p019ui.Modifier r22, float r23, androidx.compose.runtime.InterfaceC3048a r24, int r25, int r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 943
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18412c0.m45798d(uc3.i, uc3.j, androidx.compose.ui.Modifier, float, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final void m45799e(@NotNull AbstractC75457i listSize, @NotNull AbstractC75458j listStyle, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) throws Resources.NotFoundException {
        int i16;
        AbstractC75457i abstractC75457i;
        AbstractC75458j abstractC75458j;
        Modifier modifier2;
        Intrinsics.checkNotNullParameter(listSize, "listSize");
        Intrinsics.checkNotNullParameter(listStyle, "listStyle");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-647866413);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(listSize) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(listStyle) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            abstractC75458j = listStyle;
            abstractC75457i = listSize;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-647866413, i16, -1, "com.expediagroup.egds.components.core.composables.EGDSList (EGDSList.kt:90)");
            }
            m45798d(listSize, listStyle, modifier3, 0.0f, interfaceC3048aMo12172C, (i16 & 14) | 3072 | (i16 & 112) | (i16 & 896), 0);
            abstractC75457i = listSize;
            abstractC75458j = listStyle;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(abstractC75457i, abstractC75458j, modifier2, i14, i15));
        }
    }

    /* renamed from: f */
    public static final void m45800f(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(228887335);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(228887335, i14, -1, "com.expediagroup.egds.components.core.composables.ItemSpacing (EGDSList.kt:252)");
            }
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48165H2(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(i14));
        }
    }

    /* renamed from: g */
    public static final void m45801g(AbstractC75457i abstractC75457i, EGDSListIconItem eGDSListIconItem, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1292197163);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC75457i) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(eGDSListIconItem) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1292197163, i15, -1, "com.expediagroup.egds.components.core.composables.ListIcon (EGDSList.kt:363)");
            }
            int i16 = i15 & 14;
            C2801r1.m11139a(C36377f.m108772c(eGDSListIconItem.getIconRes(), interfaceC3048aMo12172C, 0), null, FocusableKt.m6657c(C3519q2.m15206a(C2043r1.m7587v(m45815u(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, abstractC75457i.m236624d(interfaceC3048aMo12172C, i16), 0.0f, 11, null), abstractC75457i.m236621a(interfaceC3048aMo12172C, i16).m257827s(), abstractC75457i.m236623c(interfaceC3048aMo12172C, i16), (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())), abstractC75457i.m236623c(interfaceC3048aMo12172C, i16)), "iconImage"), false, null, 2, null), eGDSListIconItem.getItemStyle().m236619b(interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, 56, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j(abstractC75457i, eGDSListIconItem, i14));
        }
    }

    /* renamed from: h */
    public static final void m45802h(AbstractC75457i abstractC75457i, int i14, EGDSListIconItem eGDSListIconItem, int i15, String str, float f14, InterfaceC3048a interfaceC3048a, int i16) {
        int i17;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1102087795);
        if ((i16 & 14) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12268t(abstractC75457i) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 896) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(eGDSListIconItem) ? 256 : 128;
        }
        if ((i16 & 7168) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 2048 : 1024;
        }
        if ((57344 & i16) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(str) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 458752) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12277w(f14) ? 131072 : 65536;
        }
        if ((374491 & i17) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1102087795, i17, -1, "com.expediagroup.egds.components.core.composables.ListIconText (EGDSList.kt:340)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String strM178526g = C57259a.m178526g(i14, i15, interfaceC3048aMo12172C, ((i17 >> 3) & 14) | ((i17 >> 6) & 112));
            String text = eGDSListIconItem.getText();
            long jM236619b = eGDSListIconItem.getItemStyle().m236619b(interfaceC3048aMo12172C, 0);
            TextStyle textStyleM32277c = C7835a.m32277c(abstractC75457i.m236621a(interfaceC3048aMo12172C, i17 & 14), interfaceC3048aMo12172C, 0);
            int iM99530f = C33519j.INSTANCE.m99530f();
            Modifier modifierM6657c = FocusableKt.m6657c(companion, true, null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-472870518);
            boolean zMo12268t = ((i17 & 458752) == 131072) | interfaceC3048aMo12172C.mo12268t(strM178526g) | ((i17 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new k(f14, strM178526g, eGDSListIconItem);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(text, C43339d.m136748c(C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O, 1, null), "iconText", str), jM236619b, 0L, null, null, null, 0L, null, C33519j.m99518h(iM99530f), 0L, 0, false, 0, 0, null, textStyleM32277c, interfaceC3048a2, 0, 0, 65016);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new l(abstractC75457i, i14, eGDSListIconItem, i15, str, f14, i16));
        }
    }

    /* renamed from: i */
    public static final void m45803i(InterfaceC75450b interfaceC75450b, AbstractC75457i abstractC75457i, int i14, int i15, AbstractC75458j abstractC75458j, float f14, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        int i17;
        float f15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1954987533);
        if ((i16 & 14) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12268t(interfaceC75450b) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(abstractC75457i) ? 32 : 16;
        }
        if ((i16 & 896) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i16 & 7168) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 2048 : 1024;
        }
        if ((57344 & i16) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(abstractC75458j) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 458752) == 0) {
            f15 = f14;
            i17 |= interfaceC3048aMo12172C.mo12277w(f15) ? 131072 : 65536;
        } else {
            f15 = f14;
        }
        if ((374491 & i17) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1954987533, i17, -1, "com.expediagroup.egds.components.core.composables.ListItemContent (EGDSList.kt:221)");
            }
            if (interfaceC75450b instanceof EGDSListItemList) {
                interfaceC3048aMo12172C.mo12271u(816124513);
                m45796b(((EGDSListItemList) interfaceC75450b).getList(), C1998d1.m7352o(Modifier.INSTANCE, abstractC75457i.m236625e(interfaceC3048aMo12172C, (i17 >> 3) & 14), 0.0f, 0.0f, 0.0f, 14, null), f15, interfaceC3048aMo12172C, (i17 >> 9) & 896, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else if (interfaceC75450b instanceof EGDSListItemComposable) {
                interfaceC3048aMo12172C.mo12271u(816129881);
                ((EGDSListItemComposable) interfaceC75450b).m236615a().invoke(Float.valueOf(f14), interfaceC3048aMo12172C, Integer.valueOf((i17 >> 15) & 14));
                interfaceC3048aMo12172C.mo12262r();
            } else if (interfaceC75450b instanceof EGDSListItemView) {
                interfaceC3048aMo12172C.mo12271u(816131784);
                ((EGDSListItemView) interfaceC75450b).m236620a().invoke(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (interfaceC75450b instanceof EGDSListIconItem) {
                interfaceC3048aMo12172C.mo12271u(-469673489);
                m45802h(abstractC75457i, i14, (EGDSListIconItem) interfaceC75450b, i15, abstractC75458j.getTestTag(), f14, interfaceC3048aMo12172C, ((i17 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | (i17 & 7168) | (i17 & 458752));
                interfaceC3048aMo12172C.mo12262r();
            } else if (interfaceC75450b instanceof EGDSListItem) {
                interfaceC3048aMo12172C.mo12271u(816141875);
                m45805k((EGDSListItem) interfaceC75450b, abstractC75457i, i14, i15, abstractC75458j.getTestTag(), f14, interfaceC3048aMo12172C, i17 & 466928);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-469168096);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new m(interfaceC75450b, abstractC75457i, i14, i15, abstractC75458j, f14, i16));
        }
    }

    /* renamed from: j */
    public static final void m45804j(InterfaceC75450b interfaceC75450b, AbstractC75458j abstractC75458j, AbstractC75457i abstractC75457i, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1799096425);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(interfaceC75450b) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(abstractC75458j) ? 32 : 16;
        }
        if ((i15 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(abstractC75457i) ? 256 : 128;
        }
        if ((i15 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 2048 : 1024;
        }
        if ((i16 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1799096425, i16, -1, "com.expediagroup.egds.components.core.composables.ListItemPrefix (EGDSList.kt:193)");
            }
            if ((interfaceC75450b instanceof EGDSListItem) || ((interfaceC75450b instanceof EGDSListItemComposable) && ((EGDSListItemComposable) interfaceC75450b).getIndent())) {
                interfaceC3048aMo12172C.mo12271u(-59809727);
                if (abstractC75458j instanceof AbstractC75458j.a) {
                    interfaceC3048aMo12172C.mo12271u(-971758140);
                    m45795a(interfaceC75450b, abstractC75457i, interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 3) & 112));
                    interfaceC3048aMo12172C.mo12262r();
                } else if (abstractC75458j instanceof AbstractC75458j.c) {
                    interfaceC3048aMo12172C.mo12271u(-971755379);
                    m45806l(i14, interfaceC75450b, abstractC75457i, interfaceC3048aMo12172C, ((i16 >> 9) & 14) | ((i16 << 3) & 112) | (i16 & 896));
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-59589193);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if ((abstractC75458j instanceof AbstractC75458j.b) && (interfaceC75450b instanceof EGDSListIconItem)) {
                interfaceC3048aMo12172C.mo12271u(-59498239);
                m45801g(abstractC75457i, (EGDSListIconItem) interfaceC75450b, interfaceC3048aMo12172C, (i16 >> 6) & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-59413671);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new n(interfaceC75450b, abstractC75458j, abstractC75457i, i14, i15));
        }
    }

    /* renamed from: k */
    public static final void m45805k(EGDSListItem eGDSListItem, AbstractC75457i abstractC75457i, int i14, int i15, String str, float f14, InterfaceC3048a interfaceC3048a, int i16) {
        int i17;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-273904150);
        if ((i16 & 14) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12268t(eGDSListItem) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(abstractC75457i) ? 32 : 16;
        }
        if ((i16 & 896) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i16 & 7168) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 2048 : 1024;
        }
        if ((57344 & i16) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(str) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 458752) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12277w(f14) ? 131072 : 65536;
        }
        if ((374491 & i17) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-273904150, i17, -1, "com.expediagroup.egds.components.core.composables.ListItemText (EGDSList.kt:267)");
            }
            String strM178526g = C57259a.m178526g(i14, i15, interfaceC3048aMo12172C, (i17 >> 6) & WebSocketProtocol.PAYLOAD_SHORT);
            String text = eGDSListItem.getText();
            long jM236619b = eGDSListItem.getItemStyle().m236619b(interfaceC3048aMo12172C, 0);
            TextStyle textStyleM32277c = C7835a.m32277c(abstractC75457i.m236621a(interfaceC3048aMo12172C, (i17 >> 3) & 14), interfaceC3048aMo12172C, 0);
            int iM99530f = C33519j.INSTANCE.m99530f();
            Modifier modifierM6657c = FocusableKt.m6657c(Modifier.INSTANCE, true, null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-76385159);
            boolean zMo12268t = ((i17 & 458752) == 131072) | interfaceC3048aMo12172C.mo12268t(strM178526g) | ((i17 & 14) == 4);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new o(f14, strM178526g, eGDSListItem);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(text, C43339d.m136748c(C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O, 1, null), "listItemText", str), jM236619b, 0L, null, null, null, 0L, null, C33519j.m99518h(iM99530f), 0L, 0, false, 0, 0, null, textStyleM32277c, interfaceC3048a2, 0, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new p(eGDSListItem, abstractC75457i, i14, i15, str, f14, i16));
        }
    }

    /* renamed from: l */
    public static final void m45806l(int i14, InterfaceC75450b interfaceC75450b, AbstractC75457i abstractC75457i, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        long jM45817w;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-500366525);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC75450b) ? 32 : 16;
        }
        if ((i15 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(abstractC75457i) ? 256 : 128;
        }
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-500366525, i16, -1, "com.expediagroup.egds.components.core.composables.ListNumber (EGDSList.kt:312)");
            }
            if (interfaceC75450b instanceof EGDSListItem) {
                interfaceC3048aMo12172C.mo12271u(1115071122);
                jM45817w = ((EGDSListItem) interfaceC75450b).getItemStyle().m236619b(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1115071871);
                jM45817w = m45817w(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            int i17 = (i16 >> 6) & 14;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(i14 + TypeaheadConstants.DOT_VALUE, C77028m.m241495c(C2043r1.m7557A(FocusableKt.m6657c(C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null), false, null, 2, null), abstractC75457i.m236625e(interfaceC3048aMo12172C, i17)), q.f56518d), jM45817w, 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0L, 0, false, 0, 0, null, C7835a.m32277c(abstractC75457i.m236621a(interfaceC3048aMo12172C, i17), interfaceC3048aMo12172C, 0), interfaceC3048a2, 0, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new r(i14, interfaceC75450b, abstractC75457i, i15));
        }
    }

    /* renamed from: u */
    public static final Modifier m45815u(Modifier modifier, long j14, float f14, InterfaceC42755d interfaceC42755d) {
        return C2066z0.m7644e(modifier, 0.0f, C42759h.m134762p(C36378g.m108774a(j14, interfaceC42755d) - C42759h.m134762p(f14 / 2.0f)), 1, null);
    }

    /* renamed from: v */
    public static final int m45816v(int i14, InterfaceC75450b interfaceC75450b) {
        return ((interfaceC75450b instanceof EGDSListIconItem) || (interfaceC75450b instanceof EGDSListItem) || (interfaceC75450b instanceof EGDSListItemComposable)) ? i14 + 1 : i14;
    }

    /* renamed from: w */
    public static final long m45817w(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(82609722);
        if (C3049b.m12463J()) {
            C3049b.m12472S(82609722, i14, -1, "com.expediagroup.egds.components.core.composables.listDefaultColor (EGDSList.kt:385)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM46908Gh = colorM13116j == null ? C18516a.f60310a.m46908Gh(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM46908Gh;
    }
}
