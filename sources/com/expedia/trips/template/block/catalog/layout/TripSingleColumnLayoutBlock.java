package com.expedia.trips.template.block.catalog.layout;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.C3274k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.trips.template.block.TripsTemplateBlock;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.tokens.C18518c;
import ev2.C25776b;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.Deprecated;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mv2.C53253h;
import org.jetbrains.annotations.NotNull;
import pw2.C61397i;
import sb3.AbstractC68185j;
import sb3.EnumC68193r;
import tv2.C74247k0;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripSingleColumnLayoutBlock.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\f\u0010\u0006J7\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016J8\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\b2\u000e\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001cH\u0017¢\u0006\u0004\b\u001f\u0010 ¨\u0006#²\u0006\u000e\u0010\"\u001a\u00020!8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/layout/TripSingleColumnLayoutBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "", "SnackbarHost", "(Landroidx/compose/runtime/a;I)V", "", "Lcom/expedia/bookings/data/template/TemplateComponent;", "templateComponents", "SingleColumnLayoutContent", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "ShowLoadingSpinnerItineraryTab", "Landroidx/compose/material/h3;", "snackBarHostState", "Ltz2/v;", "tracking", "Landroid/content/Context;", "context", "Landroid/view/View;", "view", "SubscribeSignal", "(Landroidx/compose/material/h3;Ltz2/v;Landroid/content/Context;Landroid/view/View;Landroidx/compose/runtime/a;II)V", "Ltv2/s0;", "payload", "onSignalPayloadReceived", "(Ltv2/s0;Landroidx/compose/material/h3;Ltz2/v;Landroid/content/Context;Landroid/view/View;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "", "showLoadingSpinner", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripSingleColumnLayoutBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripSingleColumnLayoutBlock INSTANCE = new TripSingleColumnLayoutBlock();

    /* compiled from: TripSingleColumnLayoutBlock.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.trips.template.block.catalog.layout.TripSingleColumnLayoutBlock", m123675f = "TripSingleColumnLayoutBlock.kt", m123676l = {202}, m123677m = "onSignalPayloadReceived")
    /* renamed from: com.expedia.trips.template.block.catalog.layout.TripSingleColumnLayoutBlock$onSignalPayloadReceived$1 */
    public static final class C182031 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C182031(Continuation<? super C182031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripSingleColumnLayoutBlock.this.onSignalPayloadReceived(null, null, null, null, null, this);
        }
    }

    private TripSingleColumnLayoutBlock() {
        super(TripsTemplateBlockType.TRIP_SINGLE_COLUMN_LAYOUT_BLOCK.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ShowLoadingSpinnerItineraryTab(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1204047593);
        if ((i14 & 1) == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1204047593, i14, -1, "com.expedia.trips.template.block.catalog.layout.TripSingleColumnLayoutBlock.ShowLoadingSpinnerItineraryTab (TripSingleColumnLayoutBlock.kt:151)");
            }
            interfaceC3048aMo12172C.mo12271u(-1834384811);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1834382698);
            boolean z14 = C25776b.m76524i(null, interfaceC3048aMo12172C, 0, 1) || C61397i.m191831e(null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            ShowLoadingSpinnerItineraryTab$lambda$14(interfaceC53449i1, z14);
            if (ShowLoadingSpinnerItineraryTab$lambda$13(interfaceC53449i1)) {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7571f = C2043r1.m7571f(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48509y5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), 0.0f, 1, null);
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C18422e0.m45866b(AbstractC68185j.c.f272777i, C2024l.f10204a.mo7508d(companion, companion2.m12799b()), null, interfaceC3048aMo12172C, AbstractC68185j.c.f272778j, 4);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.catalog.layout.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripSingleColumnLayoutBlock.ShowLoadingSpinnerItineraryTab$lambda$16(this.f55350d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean ShowLoadingSpinnerItineraryTab$lambda$13(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    private static final void ShowLoadingSpinnerItineraryTab$lambda$14(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowLoadingSpinnerItineraryTab$lambda$16(TripSingleColumnLayoutBlock tripSingleColumnLayoutBlock, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        tripSingleColumnLayoutBlock.ShowLoadingSpinnerItineraryTab(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0206  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void SingleColumnLayoutContent(final java.util.List<com.expedia.bookings.data.template.TemplateComponent> r13, androidx.compose.runtime.InterfaceC3048a r14, final int r15) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.template.block.catalog.layout.TripSingleColumnLayoutBlock.SingleColumnLayoutContent(java.util.List, androidx.compose.runtime.a, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SingleColumnLayoutContent$lambda$11(TripSingleColumnLayoutBlock tripSingleColumnLayoutBlock, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        tripSingleColumnLayoutBlock.SingleColumnLayoutContent(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SingleColumnLayoutContent$lambda$7$lambda$6(TemplateComponent templateComponent) {
        Intrinsics.checkNotNullParameter(templateComponent, "templateComponent");
        return Intrinsics.m123810e(templateComponent.getType(), TripsTemplateBlockType.LEGACY_TRIP_NAV_BAR.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SingleColumnLayoutContent$lambda$9$lambda$8(TemplateComponent templateComponent) {
        Intrinsics.checkNotNullParameter(templateComponent, "templateComponent");
        return Intrinsics.m123810e(templateComponent.getType(), TripsTemplateBlockType.TRIPS_PAGE_HEADER_TOOLBAR_BLOCK.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void SnackbarHost(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(799100274);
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
                C3049b.m12472S(799100274, i15, -1, "com.expedia.trips.template.block.catalog.layout.TripSingleColumnLayoutBlock.SnackbarHost (TripSingleColumnLayoutBlock.kt:113)");
            }
            SubscribeSignal(null, null, null, null, interfaceC3048aMo12172C, (i15 << 12) & 57344, 15);
            C18467w0.m46480b(C3274k.m13892a(Modifier.INSTANCE, Float.MAX_VALUE), C53253h.m167048d(interfaceC3048aMo12172C, 0), EnumC68193r.f272843e, interfaceC3048aMo12172C, 390, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.catalog.layout.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripSingleColumnLayoutBlock.SnackbarHost$lambda$5(this.f55348d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnackbarHost$lambda$5(TripSingleColumnLayoutBlock tripSingleColumnLayoutBlock, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        tripSingleColumnLayoutBlock.SnackbarHost(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void SubscribeSignal(androidx.compose.material.C2749h3 r23, tz2.InterfaceC74590v r24, android.content.Context r25, android.view.View r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.template.block.catalog.layout.TripSingleColumnLayoutBlock.SubscribeSignal(androidx.compose.material.h3, tz2.v, android.content.Context, android.view.View, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubscribeSignal$lambda$18$lambda$17(InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, InterfaceC74590v interfaceC74590v, Context context, View view, C74247k0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C84086k.m264625d(interfaceC84103o0, null, null, new TripSingleColumnLayoutBlock$SubscribeSignal$1$1$1(it, c2749h3, interfaceC74590v, context, view, null), 3, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubscribeSignal$lambda$19(TripSingleColumnLayoutBlock tripSingleColumnLayoutBlock, C2749h3 c2749h3, InterfaceC74590v interfaceC74590v, Context context, View view, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        tripSingleColumnLayoutBlock.SubscribeSignal(c2749h3, interfaceC74590v, context, view, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onSignalPayloadReceived(tv2.TripsToastSignalPayload r9, androidx.compose.material.C2749h3 r10, tz2.InterfaceC74590v r11, android.content.Context r12, android.view.View r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            r8 = this;
            boolean r0 = r14 instanceof com.expedia.trips.template.block.catalog.layout.TripSingleColumnLayoutBlock.C182031
            if (r0 == 0) goto L14
            r0 = r14
            com.expedia.trips.template.block.catalog.layout.TripSingleColumnLayoutBlock$onSignalPayloadReceived$1 r0 = (com.expedia.trips.template.block.catalog.layout.TripSingleColumnLayoutBlock.C182031) r0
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
            com.expedia.trips.template.block.catalog.layout.TripSingleColumnLayoutBlock$onSignalPayloadReceived$1 r0 = new com.expedia.trips.template.block.catalog.layout.TripSingleColumnLayoutBlock$onSignalPayloadReceived$1
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r8 = r5.result
            java.lang.Object r14 = du3.C23268a.m68194g()
            int r0 = r5.label
            r1 = 1
            if (r0 == 0) goto L47
            if (r0 != r1) goto L3f
            java.lang.Object r9 = r5.L$3
            r13 = r9
            android.view.View r13 = (android.view.View) r13
            java.lang.Object r9 = r5.L$2
            r12 = r9
            android.content.Context r12 = (android.content.Context) r12
            java.lang.Object r9 = r5.L$1
            r11 = r9
            tz2.v r11 = (tz2.InterfaceC74590v) r11
            java.lang.Object r9 = r5.L$0
            tv2.s0 r9 = (tv2.TripsToastSignalPayload) r9
            kotlin.ResultKt.m122984b(r8)
        L3d:
            r0 = r11
            goto L70
        L3f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L47:
            kotlin.ResultKt.m122984b(r8)
            androidx.compose.material.d3 r8 = r10.m10860b()
            if (r8 == 0) goto L53
            r8.dismiss()
        L53:
            java.lang.String r2 = r9.getToastText()
            java.lang.String r3 = r9.getActionLabel()
            r5.L$0 = r9
            r5.L$1 = r11
            r5.L$2 = r12
            r5.L$3 = r13
            r5.label = r1
            r4 = 0
            r6 = 4
            r7 = 0
            r1 = r10
            java.lang.Object r8 = androidx.compose.material.C2749h3.m10859e(r1, r2, r3, r4, r5, r6, r7)
            if (r8 != r14) goto L3d
            return r14
        L70:
            androidx.compose.material.i3 r8 = (androidx.compose.material.EnumC2754i3) r8
            ke.n r10 = r9.getImpressionAnalytics()
            if (r10 == 0) goto L8b
            java.lang.String r1 = r10.getReferrerId()
            java.lang.String r2 = r10.getLinkName()
            java.lang.String r3 = r10.getEvent()
            r5 = 8
            r6 = 0
            r4 = 0
            tz2.InterfaceC74590v.a.m234672f(r0, r1, r2, r3, r4, r5, r6)
        L8b:
            androidx.compose.material.i3 r10 = androidx.compose.material.EnumC2754i3.ActionPerformed
            if (r8 != r10) goto La9
            kotlin.jvm.functions.Function0 r8 = r9.m234024c()
            if (r8 == 0) goto L99
            r8.invoke()
            goto La9
        L99:
            pt2.e r1 = r9.getAction()
            wt2.c r2 = r9.getNavAction()
            r6 = 4
            r7 = 0
            r3 = 0
            r5 = r12
            r4 = r13
            com.expedia.trips.common.navigation.TripsNavigationActionExtensionsKt.handleNavigateToViewAction$default(r1, r2, r3, r4, r5, r6, r7)
        La9:
            kotlin.Unit r8 = kotlin.Unit.f159932a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.template.block.catalog.layout.TripSingleColumnLayoutBlock.onSignalPayloadReceived(tv2.s0, androidx.compose.material.h3, tz2.v, android.content.Context, android.view.View, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008c  */
    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    @android.annotation.SuppressLint({"UnusedMaterialScaffoldPaddingParameter"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void compose(@org.jetbrains.annotations.NotNull com.expedia.bookings.data.template.TemplateComponent r31, @org.jetbrains.annotations.NotNull com.expedia.trips.template.block.TripsTemplateContainerScope<? extends java.lang.Object> r32, androidx.compose.runtime.InterfaceC3048a r33, int r34) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.template.block.catalog.layout.TripSingleColumnLayoutBlock.compose(com.expedia.bookings.data.template.TemplateComponent, com.expedia.trips.template.block.TripsTemplateContainerScope, androidx.compose.runtime.a, int):void");
    }
}
