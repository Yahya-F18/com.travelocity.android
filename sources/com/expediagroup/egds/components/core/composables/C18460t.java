package com.expediagroup.egds.components.core.composables;

import android.content.Context;
import androidx.compose.animation.InterfaceC1813g;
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
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import db3.C21585p;
import db3.EGDSColorTheme;
import java.util.Iterator;
import java.util.List;
import jr3.C37921a;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import nc3.EGDSExpandoListItem;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p396l2.C42759h;
import p607t1.C71330i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: EGDSExpandoList.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aE\u0010\n\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aI\u0010\u0011\u001a\u00020\t*\u00020\f2\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0017\u001a\u00020\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a%\u0010\u0019\u001a\u00020\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0019\u0010\u0018\u001a\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010 \u001a\u00020\t2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u00132\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"", "Lnc3/a;", "items", "Landroidx/compose/ui/Modifier;", "modifier", "", "leadingTriggerIcon", "contentIndentation", "disabled", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Landroidx/compose/ui/Modifier;ZZZLandroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/q;", "it", "", "expandedContentDescription", "collapsedContentDescription", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/layout/q;Lnc3/a;Ljava/lang/String;Ljava/lang/String;ZZZLandroidx/compose/runtime/a;II)V", "Lkotlin/Function0;", "heading", "Lh1/c;", IconElement.JSON_PROPERTY_ICON, "d", "(Lkotlin/jvm/functions/Function2;Lh1/c;Landroidx/compose/runtime/a;I)V", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lh1/c;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/graphics/Color;", "l", "(Landroidx/compose/runtime/a;I)J", "content", "b", "(Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/runtime/a;I)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.t */
/* loaded from: classes7.dex */
public final class C18460t {

    /* compiled from: EGDSExpandoList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.t$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58188d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(1);
            this.f58188d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f58188d);
        }
    }

    /* compiled from: EGDSExpandoList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.t$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSExpandoListItem> f58189d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f58190e;

        /* renamed from: f */
        public final /* synthetic */ boolean f58191f;

        /* renamed from: g */
        public final /* synthetic */ boolean f58192g;

        /* renamed from: h */
        public final /* synthetic */ boolean f58193h;

        /* renamed from: i */
        public final /* synthetic */ int f58194i;

        /* renamed from: j */
        public final /* synthetic */ int f58195j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<EGDSExpandoListItem> list, Modifier modifier, boolean z14, boolean z15, boolean z16, int i14, int i15) {
            super(2);
            this.f58189d = list;
            this.f58190e = modifier;
            this.f58191f = z14;
            this.f58192g = z15;
            this.f58193h = z16;
            this.f58194i = i14;
            this.f58195j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18460t.m46397a(this.f58189d, this.f58190e, this.f58191f, this.f58192g, this.f58193h, interfaceC3048a, C53512x1.m167679a(this.f58194i | 1), this.f58195j);
        }
    }

    /* compiled from: EGDSExpandoList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.t$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f58196d;

        /* renamed from: e */
        public final /* synthetic */ boolean f58197e;

        /* renamed from: f */
        public final /* synthetic */ boolean f58198f;

        /* renamed from: g */
        public final /* synthetic */ int f58199g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, boolean z14, boolean z15, int i14) {
            super(2);
            this.f58196d = function2;
            this.f58197e = z14;
            this.f58198f = z15;
            this.f58199g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18460t.m46398b(this.f58196d, this.f58197e, this.f58198f, interfaceC3048a, C53512x1.m167679a(this.f58199g | 1));
        }
    }

    /* compiled from: EGDSExpandoList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.t$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC31158c f58200d;

        /* renamed from: e */
        public final /* synthetic */ int f58201e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC31158c abstractC31158c, int i14) {
            super(2);
            this.f58200d = abstractC31158c;
            this.f58201e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18460t.m46399c(this.f58200d, interfaceC3048a, C53512x1.m167679a(this.f58201e | 1));
        }
    }

    /* compiled from: EGDSExpandoList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.t$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f58202d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC31158c f58203e;

        /* renamed from: f */
        public final /* synthetic */ int f58204f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, AbstractC31158c abstractC31158c, int i14) {
            super(2);
            this.f58202d = function2;
            this.f58203e = abstractC31158c;
            this.f58204f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18460t.m46400d(this.f58202d, this.f58203e, interfaceC3048a, C53512x1.m167679a(this.f58204f | 1));
        }
    }

    /* compiled from: EGDSExpandoList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.t$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f58205d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC31158c f58206e;

        /* renamed from: f */
        public final /* synthetic */ int f58207f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, AbstractC31158c abstractC31158c, int i14) {
            super(2);
            this.f58205d = function2;
            this.f58206e = abstractC31158c;
            this.f58207f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18460t.m46401e(this.f58205d, this.f58206e, interfaceC3048a, C53512x1.m167679a(this.f58207f | 1));
        }
    }

    /* compiled from: EGDSExpandoList.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.t$g */
    public static final class g extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f58208d;

        /* renamed from: e */
        public final /* synthetic */ EGDSExpandoListItem f58209e;

        /* renamed from: f */
        public final /* synthetic */ boolean f58210f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z14, EGDSExpandoListItem eGDSExpandoListItem, boolean z15) {
            super(0);
            this.f58208d = z14;
            this.f58209e = eGDSExpandoListItem;
            this.f58210f = z15;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f58208d) {
                return;
            }
            this.f58209e.m168978e().invoke(Boolean.valueOf(!this.f58210f));
        }
    }

    /* compiled from: EGDSExpandoList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.t$h */
    public static final class h extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f58211d;

        /* renamed from: e */
        public final /* synthetic */ String f58212e;

        /* renamed from: f */
        public final /* synthetic */ String f58213f;

        /* renamed from: g */
        public final /* synthetic */ EGDSExpandoListItem f58214g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z14, String str, String str2, EGDSExpandoListItem eGDSExpandoListItem) {
            super(1);
            this.f58211d = z14;
            this.f58212e = str;
            this.f58213f = str2;
            this.f58214g = eGDSExpandoListItem;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241664t0(semantics, this.f58211d ? this.f58212e : this.f58213f);
            String contentDescription = this.f58214g.getContentDescription();
            if (contentDescription != null) {
                C77035t.m241632d0(semantics, contentDescription);
            }
        }
    }

    /* compiled from: EGDSExpandoList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/animation/g;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/animation/g;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.t$i */
    public static final class i extends Lambda implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSExpandoListItem f58215d;

        /* renamed from: e */
        public final /* synthetic */ boolean f58216e;

        /* renamed from: f */
        public final /* synthetic */ boolean f58217f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(EGDSExpandoListItem eGDSExpandoListItem, boolean z14, boolean z15) {
            super(3);
            this.f58215d = eGDSExpandoListItem;
            this.f58216e = z14;
            this.f58217f = z15;
        }

        /* renamed from: a */
        public final void m46409a(@NotNull InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1256629852, i14, -1, "com.expediagroup.egds.components.core.composables.ListItem.<anonymous> (EGDSExpandoList.kt:154)");
            }
            C18460t.m46398b(this.f58215d.m168976c(), this.f58216e, this.f58217f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m46409a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSExpandoList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.t$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2039q f58218d;

        /* renamed from: e */
        public final /* synthetic */ EGDSExpandoListItem f58219e;

        /* renamed from: f */
        public final /* synthetic */ String f58220f;

        /* renamed from: g */
        public final /* synthetic */ String f58221g;

        /* renamed from: h */
        public final /* synthetic */ boolean f58222h;

        /* renamed from: i */
        public final /* synthetic */ boolean f58223i;

        /* renamed from: j */
        public final /* synthetic */ boolean f58224j;

        /* renamed from: k */
        public final /* synthetic */ int f58225k;

        /* renamed from: l */
        public final /* synthetic */ int f58226l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC2039q interfaceC2039q, EGDSExpandoListItem eGDSExpandoListItem, String str, String str2, boolean z14, boolean z15, boolean z16, int i14, int i15) {
            super(2);
            this.f58218d = interfaceC2039q;
            this.f58219e = eGDSExpandoListItem;
            this.f58220f = str;
            this.f58221g = str2;
            this.f58222h = z14;
            this.f58223i = z15;
            this.f58224j = z16;
            this.f58225k = i14;
            this.f58226l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18460t.m46402f(this.f58218d, this.f58219e, this.f58220f, this.f58221g, this.f58222h, this.f58223i, this.f58224j, interfaceC3048a, C53512x1.m167679a(this.f58225k | 1), this.f58226l);
        }
    }

    /* renamed from: a */
    public static final void m46397a(@NotNull List<EGDSExpandoListItem> items, Modifier modifier, boolean z14, boolean z15, boolean z16, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(items, "items");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1515762647);
        Modifier modifier2 = (i15 & 2) != 0 ? Modifier.INSTANCE : modifier;
        boolean z17 = (i15 & 4) != 0 ? true : z14;
        boolean z18 = (i15 & 8) != 0 ? true : z15;
        boolean z19 = (i15 & 16) != 0 ? false : z16;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1515762647, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSExpandoList (EGDSExpandoList.kt:67)");
        }
        String string = C37921a.m113651c((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), C18376R.string.focused_list_content_description_TEMPLATE).m113662l("total", String.valueOf(items.size())).m113657b().toString();
        String strM223057b = C71330i.m223057b(C18376R.string.accessibility_cont_desc_expanded, interfaceC3048aMo12172C, 0);
        String strM223057b2 = C71330i.m223057b(C18376R.string.accessibility_cont_desc_collapsed, interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12271u(579634576);
        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(string);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(string);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12262r();
        Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifier2, false, (Function1) objMo12199O, 1, null), "EGDSExpandoList");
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
        interfaceC3048aMo12172C.mo12271u(364814496);
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            int i16 = i14 << 6;
            m46402f(c2044s, (EGDSExpandoListItem) it.next(), strM223057b, strM223057b2, z17, z18, z19, interfaceC3048aMo12172C, (57344 & i16) | 6 | (458752 & i16) | (i16 & 3670016), 0);
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(items, modifier2, z17, z18, z19, i14, i15));
        }
    }

    /* renamed from: b */
    public static final void m46398b(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        float fM134762p;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1538000256);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1538000256, i15, -1, "com.expediagroup.egds.components.core.composables.ExpandoListContent (EGDSExpandoList.kt:216)");
            }
            interfaceC3048aMo12172C.mo12271u(1767871271);
            if (z14) {
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                fM134762p = C42759h.m134762p(c18518c.m48172I1(interfaceC3048aMo12172C, i16) + c18518c.m48180J1(interfaceC3048aMo12172C, i16));
            } else {
                fM134762p = C42759h.m134762p(0);
            }
            float f14 = fM134762p;
            interfaceC3048aMo12172C.mo12262r();
            if (z15) {
                interfaceC3048aMo12172C.mo12271u(-1030347081);
                Modifier modifierM6657c = FocusableKt.m6657c(C1998d1.m7352o(Modifier.INSTANCE, f14, C18518c.f60317a.m48164H1(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 12, null), false, null, 3, null);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6657c);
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
                function2.invoke(interfaceC3048aMo12172C, Integer.valueOf(i15 & 14));
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1030056487);
                Modifier modifierM6657c2 = FocusableKt.m6657c(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48164H1(interfaceC3048aMo12172C, C18518c.f60318b), f14, 0.0f, 9, null), false, null, 3, null);
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6657c2);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2024l c2024l2 = C2024l.f10204a;
                function2.invoke(interfaceC3048aMo12172C, Integer.valueOf(i15 & 14));
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(function2, z14, z15, i14));
        }
    }

    /* renamed from: c */
    public static final void m46399c(AbstractC31158c abstractC31158c, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2144397875);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2144397875, i14, -1, "com.expediagroup.egds.components.core.composables.ExpandoListTriggerIcon (EGDSExpandoList.kt:196)");
        }
        C2801r1.m11139a(abstractC31158c, null, C3519q2.m15206a(C2043r1.m7580o(Modifier.INSTANCE, C18518c.f60317a.m48172I1(interfaceC3048aMo12172C, C18518c.f60318b)), "TriggerIcon"), m46408l(interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, 56, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(abstractC31158c, i14));
        }
    }

    /* renamed from: d */
    public static final void m46400d(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, AbstractC31158c abstractC31158c, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1891253607);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1891253607, i14, -1, "com.expediagroup.egds.components.core.composables.ExpandoListWithLeadingIcon (EGDSExpandoList.kt:166)");
        }
        InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
        Modifier.Companion companion = Modifier.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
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
        m46399c(abstractC31158c, interfaceC3048aMo12172C, 8);
        C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48180J1(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
        function2.invoke(interfaceC3048aMo12172C, Integer.valueOf(i14 & 14));
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(function2, abstractC31158c, i14));
        }
    }

    /* renamed from: e */
    public static final void m46401e(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, AbstractC31158c abstractC31158c, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1415445811);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1415445811, i14, -1, "com.expediagroup.egds.components.core.composables.ExpandoListWithTrailingIcon (EGDSExpandoList.kt:180)");
        }
        InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
        InterfaceC3070c.c cVarM12806i = companion.m12806i();
        Modifier.Companion companion2 = Modifier.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
        InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
        Modifier modifierM7538e = InterfaceC2035o1.m7538e(C2038p1.f10238a, companion2, 1.0f, false, 2, null);
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
        int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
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
        function2.invoke(interfaceC3048aMo12172C, Integer.valueOf(i14 & 14));
        interfaceC3048aMo12172C.mo12244l();
        C2049t1.m7612a(C2043r1.m7557A(companion2, C18518c.f60317a.m48180J1(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
        m46399c(abstractC31158c, interfaceC3048aMo12172C, 8);
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(function2, abstractC31158c, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011c  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46402f(androidx.compose.foundation.layout.InterfaceC2039q r32, nc3.EGDSExpandoListItem r33, java.lang.String r34, java.lang.String r35, boolean r36, boolean r37, boolean r38, androidx.compose.runtime.InterfaceC3048a r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 765
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18460t.m46402f(androidx.compose.foundation.layout.q, nc3.a, java.lang.String, java.lang.String, boolean, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final long m46408l(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1977262882);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1977262882, i14, -1, "com.expediagroup.egds.components.core.composables.expandoListTriggerIconFill (EGDSExpandoList.kt:209)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM47235T6 = colorM13116j == null ? C18516a.f60310a.m47235T6(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47235T6;
    }
}
