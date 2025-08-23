package com.expedia.trips.template.block.catalog.layout;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.C3274k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.trips.template.block.TripsTemplateBlock;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import com.expedia.trips.template.block.TripsTemplateContainerBoxScope;
import com.expedia.trips.template.block.TripsTemplateContainerScope;
import com.expedia.trips.template.block.TripsTemplateContentKt;
import com.expediagroup.egds.components.core.composables.C18467w0;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mv2.C53253h;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sb3.EnumC68193r;
import tv2.C74247k0;
import tz2.InterfaceC74590v;
import wt2.InterfaceC80867b;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripOverlaySectionBlock.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000eJ0\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0015H\u0017¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/layout/TripOverlaySectionBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "", "SnackbarHost", "(Landroidx/compose/runtime/a;I)V", "Landroidx/compose/material/h3;", "snackBarHostState", "Ltz2/v;", "tracking", "Lwt2/b;", "navigator", "SubscribeSignal", "(Landroidx/compose/material/h3;Ltz2/v;Lwt2/b;Landroidx/compose/runtime/a;II)V", "Ltv2/s0;", "payload", "onSignalPayloadReceived", "(Ltv2/s0;Landroidx/compose/material/h3;Ltz2/v;Lwt2/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripOverlaySectionBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripOverlaySectionBlock INSTANCE = new TripOverlaySectionBlock();

    /* compiled from: TripOverlaySectionBlock.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.trips.template.block.catalog.layout.TripOverlaySectionBlock", m123675f = "TripOverlaySectionBlock.kt", m123676l = {100}, m123677m = "onSignalPayloadReceived")
    /* renamed from: com.expedia.trips.template.block.catalog.layout.TripOverlaySectionBlock$onSignalPayloadReceived$1 */
    public static final class C182011 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C182011(Continuation<? super C182011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripOverlaySectionBlock.this.onSignalPayloadReceived(null, null, null, null, this);
        }
    }

    private TripOverlaySectionBlock() {
        super(TripsTemplateBlockType.TRIP_OVERLAY_SECTION_BLOCK.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void SnackbarHost(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1339985774);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1339985774, i15, -1, "com.expedia.trips.template.block.catalog.layout.TripOverlaySectionBlock.SnackbarHost (TripOverlaySectionBlock.kt:61)");
            }
            SubscribeSignal(null, null, null, interfaceC3048aMo12172C, (i15 << 9) & 7168, 7);
            C18467w0.m46480b(C3274k.m13892a(Modifier.INSTANCE, Float.MAX_VALUE), C53253h.m167048d(interfaceC3048aMo12172C, 0), EnumC68193r.f272843e, interfaceC3048aMo12172C, 390, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.catalog.layout.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripOverlaySectionBlock.SnackbarHost$lambda$1(this.f55321d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnackbarHost$lambda$1(TripOverlaySectionBlock tripOverlaySectionBlock, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        tripOverlaySectionBlock.SnackbarHost(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void SubscribeSignal(androidx.compose.material.C2749h3 r18, tz2.InterfaceC74590v r19, wt2.InterfaceC80867b r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.template.block.catalog.layout.TripOverlaySectionBlock.SubscribeSignal(androidx.compose.material.h3, tz2.v, wt2.b, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubscribeSignal$lambda$3$lambda$2(InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, InterfaceC74590v interfaceC74590v, InterfaceC80867b interfaceC80867b, C74247k0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C84086k.m264625d(interfaceC84103o0, null, null, new TripOverlaySectionBlock$SubscribeSignal$1$1$1(it, c2749h3, interfaceC74590v, interfaceC80867b, null), 3, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubscribeSignal$lambda$4(TripOverlaySectionBlock tripOverlaySectionBlock, C2749h3 c2749h3, InterfaceC74590v interfaceC74590v, InterfaceC80867b interfaceC80867b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        tripOverlaySectionBlock.SubscribeSignal(c2749h3, interfaceC74590v, interfaceC80867b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onSignalPayloadReceived(tv2.TripsToastSignalPayload r9, androidx.compose.material.C2749h3 r10, tz2.InterfaceC74590v r11, wt2.InterfaceC80867b r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r8 = this;
            boolean r0 = r13 instanceof com.expedia.trips.template.block.catalog.layout.TripOverlaySectionBlock.C182011
            if (r0 == 0) goto L14
            r0 = r13
            com.expedia.trips.template.block.catalog.layout.TripOverlaySectionBlock$onSignalPayloadReceived$1 r0 = (com.expedia.trips.template.block.catalog.layout.TripOverlaySectionBlock.C182011) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            com.expedia.trips.template.block.catalog.layout.TripOverlaySectionBlock$onSignalPayloadReceived$1 r0 = new com.expedia.trips.template.block.catalog.layout.TripOverlaySectionBlock$onSignalPayloadReceived$1
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r8 = r5.result
            java.lang.Object r13 = du3.C23268a.m68194g()
            int r0 = r5.label
            r1 = 1
            if (r0 == 0) goto L42
            if (r0 != r1) goto L3a
            java.lang.Object r9 = r5.L$2
            r12 = r9
            wt2.b r12 = (wt2.InterfaceC80867b) r12
            java.lang.Object r9 = r5.L$1
            r11 = r9
            tz2.v r11 = (tz2.InterfaceC74590v) r11
            java.lang.Object r9 = r5.L$0
            tv2.s0 r9 = (tv2.TripsToastSignalPayload) r9
            kotlin.ResultKt.m122984b(r8)
        L38:
            r0 = r11
            goto L69
        L3a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L42:
            kotlin.ResultKt.m122984b(r8)
            androidx.compose.material.d3 r8 = r10.m10860b()
            if (r8 == 0) goto L4e
            r8.dismiss()
        L4e:
            java.lang.String r2 = r9.getToastText()
            java.lang.String r3 = r9.getActionLabel()
            r5.L$0 = r9
            r5.L$1 = r11
            r5.L$2 = r12
            r5.label = r1
            r4 = 0
            r6 = 4
            r7 = 0
            r1 = r10
            java.lang.Object r8 = androidx.compose.material.C2749h3.m10859e(r1, r2, r3, r4, r5, r6, r7)
            if (r8 != r13) goto L38
            return r13
        L69:
            androidx.compose.material.i3 r8 = (androidx.compose.material.EnumC2754i3) r8
            ke.n r10 = r9.getImpressionAnalytics()
            if (r10 == 0) goto L84
            java.lang.String r1 = r10.getReferrerId()
            java.lang.String r2 = r10.getLinkName()
            java.lang.String r3 = r10.getEvent()
            r5 = 8
            r6 = 0
            r4 = 0
            tz2.InterfaceC74590v.a.m234672f(r0, r1, r2, r3, r4, r5, r6)
        L84:
            androidx.compose.material.i3 r10 = androidx.compose.material.EnumC2754i3.ActionPerformed
            if (r8 != r10) goto L9b
            kotlin.jvm.functions.Function0 r8 = r9.m234024c()
            if (r8 == 0) goto L92
            r8.invoke()
            goto L9b
        L92:
            wt2.c r8 = r9.getNavAction()
            if (r8 == 0) goto L9b
            r12.navigate(r8)
        L9b:
            kotlin.Unit r8 = kotlin.Unit.f159932a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.template.block.catalog.layout.TripOverlaySectionBlock.onSignalPayloadReceived(tv2.s0, androidx.compose.material.h3, tz2.v, wt2.b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(-47919951);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-47919951, i14, -1, "com.expedia.trips.template.block.catalog.layout.TripOverlaySectionBlock.compose (TripOverlaySectionBlock.kt:37)");
        }
        interfaceC3048a.mo12271u(-1002574178);
        boolean zMo12268t = interfaceC3048a.mo12268t(component);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            List<TemplateComponent> children = component.getChildren();
            if (children == null) {
                children = C41063f.m123527n();
            }
            objMo12199O = children;
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final List list = (List) objMo12199O;
        interfaceC3048a.mo12262r();
        C2821u2.m11207a(C2043r1.m7571f(C3519q2.m15206a(Modifier.INSTANCE, getBlockId()), 0.0f, 1, null), null, null, null, ComposableSingletons$TripOverlaySectionBlockKt.INSTANCE.m280072getLambda1$trips_release(), null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(300866611, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.template.block.catalog.layout.TripOverlaySectionBlock.compose.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC2006f1, interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a2, int i15) {
                Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                if ((i15 & 6) == 0) {
                    i15 |= interfaceC3048a2.mo12268t(paddingValues) ? 4 : 2;
                }
                if ((i15 & 19) == 18 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(300866611, i15, -1, "com.expedia.trips.template.block.catalog.layout.TripOverlaySectionBlock.compose.<anonymous> (TripOverlaySectionBlock.kt:51)");
                }
                Modifier modifierM7347j = C1998d1.m7347j(Modifier.INSTANCE, paddingValues);
                List<TemplateComponent> list2 = list;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7347j);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.mo12169B()) {
                    interfaceC3048a2.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                TripsTemplateContentKt.TripsTemplateBlockContent(list2, new TripsTemplateContainerBoxScope(C2024l.f10204a), interfaceC3048a2, 0, 0);
                interfaceC3048a2.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, 24576, 12582912, 131054);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
