package com.google.accompanist.flowlayout;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.Deprecated;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42754c;
import p396l2.C42765n;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.EnumC42771t;

/* compiled from: Flow.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aq\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\b\u0002\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\f\b\u0002\u0010\f\u001a\u00060\u0004j\u0002`\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001aq\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\b\u0002\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\f\b\u0002\u0010\f\u001a\u00060\u0004j\u0002`\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0011\u001ak\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\n\u0010\f\u001a\u00060\u0004j\u0002`\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\u0016*\u001a\b\u0007\u0010\u001a\"\u00020\u00042\u00020\u0004B\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/google/accompanist/flowlayout/e;", "mainAxisSize", "Lcom/google/accompanist/flowlayout/c;", "Lcom/google/accompanist/flowlayout/FlowMainAxisAlignment;", "mainAxisAlignment", "Ll2/h;", "mainAxisSpacing", "Lcom/google/accompanist/flowlayout/a;", "crossAxisAlignment", "crossAxisSpacing", "lastLineMainAxisAlignment", "Lkotlin/Function0;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lcom/google/accompanist/flowlayout/e;Lcom/google/accompanist/flowlayout/c;FLcom/google/accompanist/flowlayout/a;FLcom/google/accompanist/flowlayout/c;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "b", "Lcom/google/accompanist/flowlayout/b;", ListElement.JSON_PROPERTY_ORIENTATION, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lcom/google/accompanist/flowlayout/b;Lcom/google/accompanist/flowlayout/e;Lcom/google/accompanist/flowlayout/c;FLcom/google/accompanist/flowlayout/a;FLcom/google/accompanist/flowlayout/c;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lkotlin/Deprecated;", GrowthMobileProviderImpl.MESSAGE, "\naccompanist/FlowMainAxisAlignment is deprecated.\nFor more migration information, please visit https://google.github.io/accompanist/flowlayout/\n", "FlowMainAxisAlignment", "flowlayout_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes10.dex */
public final class FlowKt {

    /* compiled from: Flow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.google.accompanist.flowlayout.FlowKt$a */
    public static final class C18760a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f61095d;

        /* renamed from: e */
        public final /* synthetic */ EnumC18765b f61096e;

        /* renamed from: f */
        public final /* synthetic */ EnumC18768e f61097f;

        /* renamed from: g */
        public final /* synthetic */ EnumC18766c f61098g;

        /* renamed from: h */
        public final /* synthetic */ float f61099h;

        /* renamed from: i */
        public final /* synthetic */ EnumC18764a f61100i;

        /* renamed from: j */
        public final /* synthetic */ float f61101j;

        /* renamed from: k */
        public final /* synthetic */ EnumC18766c f61102k;

        /* renamed from: l */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f61103l;

        /* renamed from: m */
        public final /* synthetic */ int f61104m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C18760a(Modifier modifier, EnumC18765b enumC18765b, EnumC18768e enumC18768e, EnumC18766c enumC18766c, float f14, EnumC18764a enumC18764a, float f15, EnumC18766c enumC18766c2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f61095d = modifier;
            this.f61096e = enumC18765b;
            this.f61097f = enumC18768e;
            this.f61098g = enumC18766c;
            this.f61099h = f14;
            this.f61100i = enumC18764a;
            this.f61101j = f15;
            this.f61102k = enumC18766c2;
            this.f61103l = function2;
            this.f61104m = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            FlowKt.m49504a(this.f61095d, this.f61096e, this.f61097f, this.f61098g, this.f61099h, this.f61100i, this.f61101j, this.f61102k, this.f61103l, interfaceC3048a, C53512x1.m167679a(this.f61104m | 1));
        }
    }

    /* compiled from: Flow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.google.accompanist.flowlayout.FlowKt$b */
    public static final class C18761b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f61105d;

        /* renamed from: e */
        public final /* synthetic */ EnumC18768e f61106e;

        /* renamed from: f */
        public final /* synthetic */ EnumC18766c f61107f;

        /* renamed from: g */
        public final /* synthetic */ float f61108g;

        /* renamed from: h */
        public final /* synthetic */ EnumC18764a f61109h;

        /* renamed from: i */
        public final /* synthetic */ float f61110i;

        /* renamed from: j */
        public final /* synthetic */ EnumC18766c f61111j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f61112k;

        /* renamed from: l */
        public final /* synthetic */ int f61113l;

        /* renamed from: m */
        public final /* synthetic */ int f61114m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C18761b(Modifier modifier, EnumC18768e enumC18768e, EnumC18766c enumC18766c, float f14, EnumC18764a enumC18764a, float f15, EnumC18766c enumC18766c2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f61105d = modifier;
            this.f61106e = enumC18768e;
            this.f61107f = enumC18766c;
            this.f61108g = f14;
            this.f61109h = enumC18764a;
            this.f61110i = f15;
            this.f61111j = enumC18766c2;
            this.f61112k = function2;
            this.f61113l = i14;
            this.f61114m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            FlowKt.m49505b(this.f61105d, this.f61106e, this.f61107f, this.f61108g, this.f61109h, this.f61110i, this.f61111j, this.f61112k, interfaceC3048a, C53512x1.m167679a(this.f61113l | 1), this.f61114m);
        }
    }

    /* compiled from: Flow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.google.accompanist.flowlayout.FlowKt$c */
    public static final class C18762c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f61115d;

        /* renamed from: e */
        public final /* synthetic */ EnumC18768e f61116e;

        /* renamed from: f */
        public final /* synthetic */ EnumC18766c f61117f;

        /* renamed from: g */
        public final /* synthetic */ float f61118g;

        /* renamed from: h */
        public final /* synthetic */ EnumC18764a f61119h;

        /* renamed from: i */
        public final /* synthetic */ float f61120i;

        /* renamed from: j */
        public final /* synthetic */ EnumC18766c f61121j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f61122k;

        /* renamed from: l */
        public final /* synthetic */ int f61123l;

        /* renamed from: m */
        public final /* synthetic */ int f61124m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C18762c(Modifier modifier, EnumC18768e enumC18768e, EnumC18766c enumC18766c, float f14, EnumC18764a enumC18764a, float f15, EnumC18766c enumC18766c2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f61115d = modifier;
            this.f61116e = enumC18768e;
            this.f61117f = enumC18766c;
            this.f61118g = f14;
            this.f61119h = enumC18764a;
            this.f61120i = f15;
            this.f61121j = enumC18766c2;
            this.f61122k = function2;
            this.f61123l = i14;
            this.f61124m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            FlowKt.m49506c(this.f61115d, this.f61116e, this.f61117f, this.f61118g, this.f61119h, this.f61120i, this.f61121j, this.f61122k, interfaceC3048a, C53512x1.m167679a(this.f61123l | 1), this.f61124m);
        }
    }

    @Deprecated
    /* renamed from: a */
    public static final void m49504a(Modifier modifier, final EnumC18765b enumC18765b, final EnumC18768e enumC18768e, EnumC18766c enumC18766c, float f14, EnumC18764a enumC18764a, float f15, EnumC18766c enumC18766c2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        Modifier modifier2;
        int i15;
        EnumC18766c enumC18766c3;
        float f16;
        EnumC18764a enumC18764a2;
        float f17;
        EnumC18766c enumC18766c4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1567419051);
        if ((i14 & 14) == 0) {
            modifier2 = modifier;
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC18765b) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC18768e) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            enumC18766c3 = enumC18766c;
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC18766c3) ? 2048 : 1024;
        } else {
            enumC18766c3 = enumC18766c;
        }
        if ((57344 & i14) == 0) {
            f16 = f14;
            i15 |= interfaceC3048aMo12172C.mo12277w(f16) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            f16 = f14;
        }
        if ((458752 & i14) == 0) {
            enumC18764a2 = enumC18764a;
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC18764a2) ? 131072 : 65536;
        } else {
            enumC18764a2 = enumC18764a;
        }
        if ((3670016 & i14) == 0) {
            f17 = f15;
            i15 |= interfaceC3048aMo12172C.mo12277w(f17) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            f17 = f15;
        }
        if ((29360128 & i14) == 0) {
            enumC18766c4 = enumC18766c2;
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC18766c4) ? 8388608 : 4194304;
        } else {
            enumC18766c4 = enumC18766c2;
        }
        if ((234881024 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 67108864 : 33554432;
        }
        if ((191739611 & i15) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1567419051, i15, -1, "com.google.accompanist.flowlayout.Flow (Flow.kt:183)");
            }
            final EnumC18766c enumC18766c5 = enumC18766c3;
            final float f18 = f16;
            final EnumC18764a enumC18764a3 = enumC18764a2;
            final float f19 = f17;
            final EnumC18766c enumC18766c6 = enumC18766c4;
            InterfaceC3321k0 interfaceC3321k0 = new InterfaceC3321k0() { // from class: com.google.accompanist.flowlayout.FlowKt$Flow$1

                /* compiled from: Flow.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
                @SourceDebugExtension
                /* renamed from: com.google.accompanist.flowlayout.FlowKt$Flow$1$a */
                public static final class C18759a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ List<List<AbstractC3298c1>> f61084d;

                    /* renamed from: e */
                    public final /* synthetic */ InterfaceC3327m0 f61085e;

                    /* renamed from: f */
                    public final /* synthetic */ float f61086f;

                    /* renamed from: g */
                    public final /* synthetic */ EnumC18766c f61087g;

                    /* renamed from: h */
                    public final /* synthetic */ EnumC18766c f61088h;

                    /* renamed from: i */
                    public final /* synthetic */ EnumC18765b f61089i;

                    /* renamed from: j */
                    public final /* synthetic */ int f61090j;

                    /* renamed from: k */
                    public final /* synthetic */ EnumC18764a f61091k;

                    /* renamed from: l */
                    public final /* synthetic */ List<Integer> f61092l;

                    /* renamed from: m */
                    public final /* synthetic */ List<Integer> f61093m;

                    /* compiled from: Flow.kt */
                    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
                    /* renamed from: com.google.accompanist.flowlayout.FlowKt$Flow$1$a$a */
                    public /* synthetic */ class a {

                        /* renamed from: a */
                        public static final /* synthetic */ int[] f61094a;

                        static {
                            int[] iArr = new int[EnumC18764a.values().length];
                            try {
                                iArr[EnumC18764a.f61126e.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[EnumC18764a.f61127f.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            try {
                                iArr[EnumC18764a.f61125d.ordinal()] = 3;
                            } catch (NoSuchFieldError unused3) {
                            }
                            f61094a = iArr;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C18759a(List<List<AbstractC3298c1>> list, InterfaceC3327m0 interfaceC3327m0, float f14, EnumC18766c enumC18766c, EnumC18766c enumC18766c2, EnumC18765b enumC18765b, int i14, EnumC18764a enumC18764a, List<Integer> list2, List<Integer> list3) {
                        super(1);
                        this.f61084d = list;
                        this.f61085e = interfaceC3327m0;
                        this.f61086f = f14;
                        this.f61087g = enumC18766c;
                        this.f61088h = enumC18766c2;
                        this.f61089i = enumC18765b;
                        this.f61090j = i14;
                        this.f61091k = enumC18764a;
                        this.f61092l = list2;
                        this.f61093m = list3;
                    }

                    /* renamed from: a */
                    public final void m49514a(@NotNull AbstractC3298c1.a layout) {
                        int iIntValue;
                        Iterator it;
                        int[] iArr;
                        List<Integer> list;
                        int i14;
                        int i15;
                        Intrinsics.checkNotNullParameter(layout, "$this$layout");
                        List<List<AbstractC3298c1>> list2 = this.f61084d;
                        InterfaceC3327m0 interfaceC3327m0 = this.f61085e;
                        float f14 = this.f61086f;
                        EnumC18766c enumC18766c = this.f61087g;
                        EnumC18766c enumC18766c2 = this.f61088h;
                        EnumC18765b enumC18765b = this.f61089i;
                        int i16 = this.f61090j;
                        EnumC18764a enumC18764a = this.f61091k;
                        List<Integer> list3 = this.f61092l;
                        List<Integer> list4 = this.f61093m;
                        int i17 = 0;
                        for (Object obj : list2) {
                            int i18 = i17 + 1;
                            if (i17 < 0) {
                                C41063f.m123537x();
                            }
                            List list5 = (List) obj;
                            int size = list5.size();
                            int[] iArr2 = new int[size];
                            int i19 = 0;
                            int i24 = 0;
                            while (i24 < size) {
                                List<List<AbstractC3298c1>> list6 = list2;
                                iArr2[i24] = FlowKt.m49508e((AbstractC3298c1) list5.get(i24), enumC18765b) + (i24 < C41063f.m123529p(list5) ? interfaceC3327m0.mo6757S0(f14) : 0);
                                i24++;
                                list2 = list6;
                            }
                            List<List<AbstractC3298c1>> list7 = list2;
                            C2008g.m arrangement = i17 < C41063f.m123529p(list7) ? enumC18766c.getArrangement() : enumC18766c2.getArrangement();
                            int[] iArr3 = new int[size];
                            for (int i25 = 0; i25 < size; i25++) {
                                iArr3[i25] = 0;
                            }
                            arrangement.mo7443c(interfaceC3327m0, i16, iArr2, iArr3);
                            Iterator it4 = list5.iterator();
                            int i26 = 0;
                            while (it4.hasNext()) {
                                Object next = it4.next();
                                int i27 = i26 + 1;
                                if (i26 < 0) {
                                    C41063f.m123537x();
                                }
                                AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) next;
                                int i28 = a.f61094a[enumC18764a.ordinal()];
                                if (i28 == 1) {
                                    iIntValue = i19;
                                } else if (i28 == 2) {
                                    iIntValue = list3.get(i17).intValue() - FlowKt.m49507d(abstractC3298c1, enumC18765b);
                                } else {
                                    if (i28 != 3) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    iIntValue = C42765n.m134811k(InterfaceC3070c.INSTANCE.m12802e().mo12797a(C42769r.INSTANCE.m134850a(), C42770s.m134851a(i19, list3.get(i17).intValue() - FlowKt.m49507d(abstractC3298c1, enumC18765b)), EnumC42771t.Ltr));
                                }
                                if (enumC18765b == EnumC18765b.f61130d) {
                                    list = list3;
                                    iArr = iArr3;
                                    it = it4;
                                    i14 = i17;
                                    i15 = 0;
                                    AbstractC3298c1.a.m14004i(layout, abstractC3298c1, iArr3[i26], list4.get(i17).intValue() + iIntValue, 0.0f, 4, null);
                                } else {
                                    it = it4;
                                    iArr = iArr3;
                                    list = list3;
                                    i14 = i17;
                                    i15 = 0;
                                    AbstractC3298c1.a.m14004i(layout, abstractC3298c1, list4.get(i14).intValue() + iIntValue, iArr[i26], 0.0f, 4, null);
                                }
                                i17 = i14;
                                i26 = i27;
                                list3 = list;
                                iArr3 = iArr;
                                it4 = it;
                                i19 = i15;
                            }
                            i17 = i18;
                            list2 = list7;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                        m49514a(aVar);
                        return Unit.f159932a;
                    }
                }

                /* renamed from: a */
                public static final boolean m49512a(List<AbstractC3298c1> list, Ref.IntRef intRef, InterfaceC3327m0 interfaceC3327m0, float f24, OrientationIndependentConstraints orientationIndependentConstraints, EnumC18765b enumC18765b2, AbstractC3298c1 abstractC3298c1) {
                    return list.isEmpty() || (intRef.f160326d + interfaceC3327m0.mo6757S0(f24)) + FlowKt.m49508e(abstractC3298c1, enumC18765b2) <= orientationIndependentConstraints.getMainAxisMax();
                }

                /* renamed from: b */
                private static final void m49513b(List<List<AbstractC3298c1>> list, Ref.IntRef intRef, InterfaceC3327m0 interfaceC3327m0, float f24, List<AbstractC3298c1> list2, List<Integer> list3, Ref.IntRef intRef2, List<Integer> list4, Ref.IntRef intRef3, Ref.IntRef intRef4) {
                    List<List<AbstractC3298c1>> list5 = list;
                    if (!list5.isEmpty()) {
                        intRef.f160326d += interfaceC3327m0.mo6757S0(f24);
                    }
                    list5.add(CollectionsKt.m123352q1(list2));
                    list3.add(Integer.valueOf(intRef2.f160326d));
                    list4.add(Integer.valueOf(intRef.f160326d));
                    intRef.f160326d += intRef2.f160326d;
                    intRef3.f160326d = Math.max(intRef3.f160326d, intRef4.f160326d);
                    list2.clear();
                    intRef4.f160326d = 0;
                    intRef2.f160326d = 0;
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
                @NotNull
                /* renamed from: c */
                public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> measurables, long j14) {
                    ArrayList arrayList;
                    ArrayList arrayList2;
                    ArrayList arrayList3;
                    ArrayList arrayList4;
                    Ref.IntRef intRef;
                    AbstractC3298c1 abstractC3298c1;
                    Ref.IntRef intRef2;
                    Ref.IntRef intRef3;
                    InterfaceC3327m0 Layout = interfaceC3327m0;
                    Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
                    Intrinsics.checkNotNullParameter(measurables, "measurables");
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = arrayList6;
                    Ref.IntRef intRef4 = new Ref.IntRef();
                    Ref.IntRef intRef5 = new Ref.IntRef();
                    ArrayList arrayList9 = new ArrayList();
                    Ref.IntRef intRef6 = new Ref.IntRef();
                    Ref.IntRef intRef7 = new Ref.IntRef();
                    ArrayList arrayList10 = arrayList9;
                    OrientationIndependentConstraints orientationIndependentConstraints = new OrientationIndependentConstraints(j14, enumC18765b, null);
                    long jM134740b = enumC18765b == EnumC18765b.f61130d ? C42754c.m134740b(0, orientationIndependentConstraints.getMainAxisMax(), 0, 0, 13, null) : C42754c.m134740b(0, 0, 0, orientationIndependentConstraints.getMainAxisMax(), 7, null);
                    Iterator<? extends InterfaceC3318j0> it = measurables.iterator();
                    while (it.hasNext()) {
                        AbstractC3298c1 abstractC3298c1Mo14089Y0 = it.next().mo14089Y0(jM134740b);
                        OrientationIndependentConstraints orientationIndependentConstraints2 = orientationIndependentConstraints;
                        if (m49512a(arrayList10, intRef6, Layout, f18, orientationIndependentConstraints, enumC18765b, abstractC3298c1Mo14089Y0)) {
                            Layout = interfaceC3327m0;
                            arrayList = arrayList10;
                            arrayList2 = arrayList5;
                            arrayList3 = arrayList7;
                            arrayList4 = arrayList8;
                            intRef = intRef6;
                            abstractC3298c1 = abstractC3298c1Mo14089Y0;
                            intRef2 = intRef5;
                            intRef3 = intRef7;
                        } else {
                            Layout = interfaceC3327m0;
                            arrayList = arrayList10;
                            arrayList2 = arrayList5;
                            arrayList3 = arrayList7;
                            arrayList4 = arrayList8;
                            intRef = intRef6;
                            abstractC3298c1 = abstractC3298c1Mo14089Y0;
                            intRef2 = intRef5;
                            intRef3 = intRef7;
                            m49513b(arrayList2, intRef2, Layout, f19, arrayList, arrayList4, intRef3, arrayList3, intRef4, intRef);
                        }
                        if (!arrayList.isEmpty()) {
                            intRef.f160326d += Layout.mo6757S0(f18);
                        }
                        arrayList.add(abstractC3298c1);
                        intRef.f160326d += FlowKt.m49508e(abstractC3298c1, enumC18765b);
                        intRef3.f160326d = Math.max(intRef3.f160326d, FlowKt.m49507d(abstractC3298c1, enumC18765b));
                        intRef5 = intRef2;
                        arrayList8 = arrayList4;
                        intRef7 = intRef3;
                        intRef6 = intRef;
                        arrayList7 = arrayList3;
                        arrayList5 = arrayList2;
                        arrayList10 = arrayList;
                        orientationIndependentConstraints = orientationIndependentConstraints2;
                    }
                    OrientationIndependentConstraints orientationIndependentConstraints3 = orientationIndependentConstraints;
                    ArrayList arrayList11 = arrayList8;
                    Ref.IntRef intRef8 = intRef7;
                    ArrayList arrayList12 = arrayList10;
                    ArrayList arrayList13 = arrayList5;
                    ArrayList arrayList14 = arrayList7;
                    Ref.IntRef intRef9 = intRef6;
                    Ref.IntRef intRef10 = intRef5;
                    if (!arrayList12.isEmpty()) {
                        m49513b(arrayList13, intRef10, Layout, f19, arrayList12, arrayList11, intRef8, arrayList14, intRef4, intRef9);
                    }
                    int iMax = (orientationIndependentConstraints3.getMainAxisMax() == Integer.MAX_VALUE || enumC18768e != EnumC18768e.f61148e) ? Math.max(intRef4.f160326d, orientationIndependentConstraints3.getMainAxisMin()) : orientationIndependentConstraints3.getMainAxisMax();
                    int iMax2 = Math.max(intRef10.f160326d, orientationIndependentConstraints3.getCrossAxisMin());
                    EnumC18765b enumC18765b2 = enumC18765b;
                    EnumC18765b enumC18765b3 = EnumC18765b.f61130d;
                    return InterfaceC3327m0.m14130T0(interfaceC3327m0, enumC18765b2 == enumC18765b3 ? iMax : iMax2, enumC18765b2 == enumC18765b3 ? iMax2 : iMax, null, new C18759a(arrayList13, interfaceC3327m0, f18, enumC18766c5, enumC18766c6, enumC18765b2, iMax, enumC18764a3, arrayList11, arrayList14), 4, null);
                }
            };
            interfaceC3048aMo12172C.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifier2);
            int i16 = (((((i15 >> 24) & 14) | ((i15 << 3) & 112)) << 9) & 7168) | 6;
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(2058660585);
            function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i16 >> 9) & 14));
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new C18760a(modifier2, enumC18765b, enumC18768e, enumC18766c, f14, enumC18764a, f15, enumC18766c2, function2, i14));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01ba A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011c  */
    @kotlin.Deprecated
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m49505b(androidx.compose.p019ui.Modifier r22, com.google.accompanist.flowlayout.EnumC18768e r23, com.google.accompanist.flowlayout.EnumC18766c r24, float r25, com.google.accompanist.flowlayout.EnumC18764a r26, float r27, com.google.accompanist.flowlayout.EnumC18766c r28, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.accompanist.flowlayout.FlowKt.m49505b(androidx.compose.ui.Modifier, com.google.accompanist.flowlayout.e, com.google.accompanist.flowlayout.c, float, com.google.accompanist.flowlayout.a, float, com.google.accompanist.flowlayout.c, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01ba A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011c  */
    @kotlin.Deprecated
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m49506c(androidx.compose.p019ui.Modifier r22, com.google.accompanist.flowlayout.EnumC18768e r23, com.google.accompanist.flowlayout.EnumC18766c r24, float r25, com.google.accompanist.flowlayout.EnumC18764a r26, float r27, com.google.accompanist.flowlayout.EnumC18766c r28, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.accompanist.flowlayout.FlowKt.m49506c(androidx.compose.ui.Modifier, com.google.accompanist.flowlayout.e, com.google.accompanist.flowlayout.c, float, com.google.accompanist.flowlayout.a, float, com.google.accompanist.flowlayout.c, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final int m49507d(AbstractC3298c1 abstractC3298c1, EnumC18765b enumC18765b) {
        return enumC18765b == EnumC18765b.f61130d ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
    }

    /* renamed from: e */
    public static final int m49508e(AbstractC3298c1 abstractC3298c1, EnumC18765b enumC18765b) {
        return enumC18765b == EnumC18765b.f61130d ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() : abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
    }
}
