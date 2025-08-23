package com.expediagroup.egds.components.core.composables;

import android.content.Context;
import androidx.compose.foundation.C1962k;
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
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2774l3;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.AbstractC3668j;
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
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import hb3.C31808e;
import java.util.ArrayList;
import java.util.List;
import jb3.C36372a;
import jb3.C36378g;
import jc3.C36492a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C72522f;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ob3.C57259a;
import ob3.C57260b;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.C42773v;
import p396l2.C42774w;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p689w1.EnumC78664a;
import p724x1.C81400d;
import p724x1.TextStyle;

/* compiled from: EGDSCheckbox.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u008b\u0001\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00002\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0081\u0001\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a.\u0010\u001c\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005¢\u0006\u0004\b\u001f\u0010 \u001a:\u0010#\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u0007H\u0003ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001ab\u0010&\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u00002\u0006\u0010%\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0007H\u0003ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a'\u0010(\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b(\u0010)\u001a;\u0010,\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u00002\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b,\u0010-\u001a\u0017\u0010.\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0000H\u0003¢\u0006\u0004\b.\u0010/\u001a\u0017\u00100\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0000H\u0001¢\u0006\u0004\b0\u0010/\u001a\u0017\u00101\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0000H\u0003¢\u0006\u0004\b1\u0010/\u001a'\u00102\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0007H\u0003¢\u0006\u0004\b2\u00103\u001a\u0017\u00105\u001a\u0002042\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b5\u00106\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00067"}, m122960d2 = {"", PillElement.JSON_PROPERTY_LABEL, "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/i1;", "Lw1/a;", "state", "", "isEnabled", "required", "suffix", "description", "error", "Lkotlin/Function1;", "", "onCheckChanged", "contentDescription", "g", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Ln0/i1;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "enabled", "h", "(Ljava/lang/String;Lw1/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Ll2/v;", "labelLineHeight", "Ll2/h;", "checkboxSize", "Ll2/d;", "density", "q", "(Landroidx/compose/ui/Modifier;JFLl2/d;)Landroidx/compose/ui/Modifier;", "currentState", "u", "(Lw1/a;)Lw1/a;", "isErrorVisible", "focused", "e", "(FLw1/a;ZLandroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;I)V", "checkboxAreaWidth", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lw1/a;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;FZLandroidx/compose/runtime/a;II)V", "d", "(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "context", "t", "(Ljava/lang/String;Ljava/lang/String;ZLandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "b", PhoneLaunchActivity.TAG, "r", "(Lw1/a;ZZLandroidx/compose/runtime/a;I)F", "Lh1/c;", "s", "(Lw1/a;Landroidx/compose/runtime/a;I)Lh1/c;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.p */
/* loaded from: classes7.dex */
public final class C18448p {

    /* compiled from: EGDSCheckbox.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.p$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57658d;

        /* renamed from: e */
        public final /* synthetic */ int f57659e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, int i14) {
            super(2);
            this.f57658d = str;
            this.f57659e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18448p.m46199a(this.f57658d, interfaceC3048a, C53512x1.m167679a(this.f57659e | 1));
        }
    }

    /* compiled from: EGDSCheckbox.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.p$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57660d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(2);
            this.f57660d = str;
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
                C3049b.m12472S(2042523025, i14, -1, "com.expediagroup.egds.components.core.composables.CheckboxError.<anonymous> (EGDSCheckbox.kt:481)");
            }
            TextStyle textStyleM228520s = C72522f.f292892a.m228520s(interfaceC3048a, C72522f.f292893b);
            long jM109034d = C36492a.f139964a.m109034d(interfaceC3048a, 6);
            int iM99530f = C33519j.INSTANCE.m99530f();
            C2711a4.m10603b(this.f57660d, C3519q2.m15206a(Modifier.INSTANCE, "checkboxError"), jM109034d, 0L, null, null, null, 0L, null, C33519j.m99518h(iM99530f), 0L, 0, false, 0, 0, null, textStyleM228520s, interfaceC3048a, 48, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSCheckbox.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.p$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57661d;

        /* renamed from: e */
        public final /* synthetic */ int f57662e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, int i14) {
            super(2);
            this.f57661d = str;
            this.f57662e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18448p.m46200b(this.f57661d, interfaceC3048a, C53512x1.m167679a(this.f57662e | 1));
        }
    }

    /* compiled from: EGDSCheckbox.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.p$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57663d;

        /* renamed from: e */
        public final /* synthetic */ String f57664e;

        /* renamed from: f */
        public final /* synthetic */ boolean f57665f;

        /* renamed from: g */
        public final /* synthetic */ Context f57666g;

        /* renamed from: h */
        public final /* synthetic */ String f57667h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, String str2, boolean z14, Context context, String str3) {
            super(1);
            this.f57663d = str;
            this.f57664e = str2;
            this.f57665f = z14;
            this.f57666g = context;
            this.f57667h = str3;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, C18448p.m46218t(this.f57663d, this.f57664e, this.f57665f, this.f57666g, this.f57667h));
        }
    }

    /* compiled from: EGDSCheckbox.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/n;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.p$e */
    public static final class e extends Lambda implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f57668d;

        /* renamed from: e */
        public final /* synthetic */ String f57669e;

        /* renamed from: f */
        public final /* synthetic */ EnumC78664a f57670f;

        /* renamed from: g */
        public final /* synthetic */ boolean f57671g;

        /* renamed from: h */
        public final /* synthetic */ String f57672h;

        /* renamed from: i */
        public final /* synthetic */ String f57673i;

        /* renamed from: j */
        public final /* synthetic */ boolean f57674j;

        /* compiled from: EGDSCheckbox.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.p$e$a */
        public static final class a extends Lambda implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f57675d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C3662g c3662g) {
                super(1);
                this.f57675d = c3662g;
            }

            /* renamed from: a */
            public final void m46221a(@NotNull C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f57675d.getTop(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m46221a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: EGDSCheckbox.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: com.expediagroup.egds.components.core.composables.p$e$b */
        public static final class b extends Lambda implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f57676d;

            /* renamed from: e */
            public final /* synthetic */ String f57677e;

            /* renamed from: f */
            public final /* synthetic */ C3662g f57678f;

            /* renamed from: g */
            public final /* synthetic */ float f57679g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C3662g c3662g, String str, C3662g c3662g2, float f14) {
                super(1);
                this.f57676d = c3662g;
                this.f57677e = str;
                this.f57678f = c3662g2;
                this.f57679g = f14;
            }

            /* renamed from: a */
            public final void m46222a(@NotNull C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                AbstractC3668j.VerticalAnchor end = this.f57676d.getEnd();
                String str = this.f57677e;
                C3660f.m15637p(constrainAs, end, (str == null || str.length() == 0) ? constrainAs.getParent().getEnd() : this.f57678f.getStart(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                constrainAs.m15655v(ConstraintLayoutKt.m15569e(InterfaceC3691y.INSTANCE.m15787c(), C42759h.m134762p(this.f57679g / 2)));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m46222a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: EGDSCheckbox.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.p$e$c */
        public static final class c extends Lambda implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f57680d;

            /* renamed from: e */
            public final /* synthetic */ C3662g f57681e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C3662g c3662g, C3662g c3662g2) {
                super(1);
                this.f57680d = c3662g;
                this.f57681e = c3662g2;
            }

            /* renamed from: a */
            public final void m46223a(@NotNull C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f57680d.getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f57681e.getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m46223a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: EGDSCheckbox.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: com.expediagroup.egds.components.core.composables.p$e$d */
        public static final class d extends Lambda implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f57682d;

            /* renamed from: e */
            public final /* synthetic */ float f57683e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C3662g c3662g, float f14) {
                super(1);
                this.f57682d = c3662g;
                this.f57683e = f14;
            }

            /* renamed from: a */
            public final void m46224a(@NotNull C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                C3660f.m15637p(constrainAs, this.f57682d.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, null);
                constrainAs.m15655v(ConstraintLayoutKt.m15570f(InterfaceC3691y.INSTANCE.m15787c(), C42759h.m134762p(this.f57683e / 2)));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m46224a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.expediagroup.egds.components.core.composables.p$e$e, reason: collision with other inner class name */
        public static final class C89585e extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f57684d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89585e(C3673l0 c3673l0) {
                super(1);
                this.f57684d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f57684d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.expediagroup.egds.components.core.composables.p$e$f */
        public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f57685d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f57686e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f57687f;

            /* renamed from: g */
            public final /* synthetic */ String f57688g;

            /* renamed from: h */
            public final /* synthetic */ EnumC78664a f57689h;

            /* renamed from: i */
            public final /* synthetic */ boolean f57690i;

            /* renamed from: j */
            public final /* synthetic */ String f57691j;

            /* renamed from: k */
            public final /* synthetic */ String f57692k;

            /* renamed from: l */
            public final /* synthetic */ float f57693l;

            /* renamed from: m */
            public final /* synthetic */ boolean f57694m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, String str, EnumC78664a enumC78664a, boolean z14, String str2, String str3, float f14, boolean z15) {
                super(2);
                this.f57686e = constraintLayoutScope;
                this.f57687f = function0;
                this.f57688g = str;
                this.f57689h = enumC78664a;
                this.f57690i = z14;
                this.f57691j = str2;
                this.f57692k = str3;
                this.f57693l = f14;
                this.f57694m = z15;
                this.f57685d = i14;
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
                int helpersHashCode = this.f57686e.getHelpersHashCode();
                this.f57686e.mo15579m();
                ConstraintLayoutScope constraintLayoutScope = this.f57686e;
                interfaceC3048a.mo12271u(-2045728389);
                ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
                C3662g c3662gM15583a = c3648aM15582q.m15583a();
                C3662g c3662gM15584b = c3648aM15582q.m15584b();
                C3662g c3662gM15585c = c3648aM15582q.m15585c();
                C3662g c3662gM15586d = c3648aM15582q.m15586d();
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                float fM134762p = C42759h.m134762p(c18518c.m48298Y0(interfaceC3048a, i15) * C57260b.m178530c(interfaceC3048a, 0));
                String str = this.f57688g;
                boolean z14 = !(str == null || str.length() == 0);
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM46215q = C18448p.m46215q(companion, C72522f.f292892a.m228522t(interfaceC3048a, C72522f.f292893b).m257827s(), fM134762p, (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g()));
                interfaceC3048a.mo12271u(-1728534667);
                boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(c3662gM15584b);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C18448p.m46203e(fM134762p, this.f57689h, z14, constraintLayoutScope.m15580o(modifierM46215q, c3662gM15583a, (Function1) objMo12199O), this.f57690i, interfaceC3048a, 0);
                interfaceC3048a.mo12271u(-1728526225);
                if (this.f57691j.length() > 0) {
                    interfaceC3048a.mo12271u(-1728523489);
                    boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12268t(this.f57692k) | interfaceC3048a.mo12268t(c3662gM15585c) | interfaceC3048a.mo12277w(this.f57693l);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new b(c3662gM15583a, this.f57692k, c3662gM15585c, this.f57693l);
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O2);
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 6);
                    int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15580o);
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
                    C18448p.m46202d(this.f57691j, this.f57694m, InterfaceC2035o1.m7538e(C2038p1.f10238a, companion, 1.0f, false, 2, null), interfaceC3048a, 0);
                    interfaceC3048a.mo12244l();
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-1728495550);
                if (this.f57692k != null) {
                    interfaceC3048a.mo12271u(-1728492393);
                    boolean zMo12268t3 = interfaceC3048a.mo12268t(c3662gM15584b) | interfaceC3048a.mo12268t(c3662gM15586d);
                    Object objMo12199O3 = interfaceC3048a.mo12199O();
                    if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new c(c3662gM15584b, c3662gM15586d);
                        interfaceC3048a.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a.mo12262r();
                    C2049t1.m7612a(C2043r1.m7557A(constraintLayoutScope.m15580o(companion, c3662gM15585c, (Function1) objMo12199O3), c18518c.m48143E4(interfaceC3048a, i15)), interfaceC3048a, 0);
                    interfaceC3048a.mo12271u(-1728481634);
                    boolean zMo12268t4 = interfaceC3048a.mo12268t(c3662gM15585c) | interfaceC3048a.mo12277w(this.f57693l);
                    Object objMo12199O4 = interfaceC3048a.mo12199O();
                    if (zMo12268t4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O4 = new d(c3662gM15585c, this.f57693l);
                        interfaceC3048a.mo12187I(objMo12199O4);
                    }
                    interfaceC3048a.mo12262r();
                    Modifier modifierM15580o2 = constraintLayoutScope.m15580o(companion, c3662gM15586d, (Function1) objMo12199O4);
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM15580o2);
                    InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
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
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    C18448p.m46204f(this.f57692k, interfaceC3048a, 0);
                    interfaceC3048a.mo12244l();
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12262r();
                if (this.f57686e.getHelpersHashCode() != helpersHashCode) {
                    this.f57687f.invoke();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(float f14, String str, EnumC78664a enumC78664a, boolean z14, String str2, String str3, boolean z15) {
            super(3);
            this.f57668d = f14;
            this.f57669e = str;
            this.f57670f = enumC78664a;
            this.f57671g = z14;
            this.f57672h = str2;
            this.f57673i = str3;
            this.f57674j = z15;
        }

        /* renamed from: a */
        public final void m46220a(@NotNull InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 14) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(740058056, i15, -1, "com.expediagroup.egds.components.core.composables.CheckboxLabelSuffix.<anonymous> (EGDSCheckbox.kt:322)");
            }
            float fM134762p = C42759h.m134762p(BoxWithConstraints.mo7530f() - this.f57668d);
            String str = this.f57669e;
            EnumC78664a enumC78664a = this.f57670f;
            boolean z14 = this.f57671g;
            String str2 = this.f57672h;
            String str3 = this.f57673i;
            boolean z15 = this.f57674j;
            interfaceC3048a.mo12197N(-270267587);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(companion, false, new C89585e(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new f(constraintLayoutScope, 0, pairM15574j.m122968b(), str, enumC78664a, z14, str2, str3, fM134762p, z15)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m46220a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCheckbox.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.p$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f57695d;

        /* renamed from: e */
        public final /* synthetic */ EnumC78664a f57696e;

        /* renamed from: f */
        public final /* synthetic */ String f57697f;

        /* renamed from: g */
        public final /* synthetic */ String f57698g;

        /* renamed from: h */
        public final /* synthetic */ boolean f57699h;

        /* renamed from: i */
        public final /* synthetic */ String f57700i;

        /* renamed from: j */
        public final /* synthetic */ String f57701j;

        /* renamed from: k */
        public final /* synthetic */ float f57702k;

        /* renamed from: l */
        public final /* synthetic */ boolean f57703l;

        /* renamed from: m */
        public final /* synthetic */ int f57704m;

        /* renamed from: n */
        public final /* synthetic */ int f57705n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Modifier modifier, EnumC78664a enumC78664a, String str, String str2, boolean z14, String str3, String str4, float f14, boolean z15, int i14, int i15) {
            super(2);
            this.f57695d = modifier;
            this.f57696e = enumC78664a;
            this.f57697f = str;
            this.f57698g = str2;
            this.f57699h = z14;
            this.f57700i = str3;
            this.f57701j = str4;
            this.f57702k = f14;
            this.f57703l = z15;
            this.f57704m = i14;
            this.f57705n = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18448p.m46201c(this.f57695d, this.f57696e, this.f57697f, this.f57698g, this.f57699h, this.f57700i, this.f57701j, this.f57702k, this.f57703l, interfaceC3048a, C53512x1.m167679a(this.f57704m | 1), this.f57705n);
        }
    }

    /* compiled from: EGDSCheckbox.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.p$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57706d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57707e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f57708f;

        /* renamed from: g */
        public final /* synthetic */ int f57709g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z14, Modifier modifier, int i14) {
            super(2);
            this.f57706d = str;
            this.f57707e = z14;
            this.f57708f = modifier;
            this.f57709g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18448p.m46202d(this.f57706d, this.f57707e, this.f57708f, interfaceC3048a, C53512x1.m167679a(this.f57709g | 1));
        }
    }

    /* compiled from: EGDSCheckbox.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.p$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC78664a f57710d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(EnumC78664a enumC78664a) {
            super(2);
            this.f57710d = enumC78664a;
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
                C3049b.m12472S(-1959274776, i14, -1, "com.expediagroup.egds.components.core.composables.CheckboxSelector.<anonymous> (EGDSCheckbox.kt:284)");
            }
            EnumC78664a enumC78664a = EnumC78664a.Off;
            EnumC78664a enumC78664a2 = this.f57710d;
            if (enumC78664a != enumC78664a2) {
                C2801r1.m11139a(C18448p.m46217s(enumC78664a2, interfaceC3048a, 0), null, null, C36492a.f139964a.m109035e(interfaceC3048a, 6), interfaceC3048a, 56, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSCheckbox.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.p$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f57711d;

        /* renamed from: e */
        public final /* synthetic */ EnumC78664a f57712e;

        /* renamed from: f */
        public final /* synthetic */ boolean f57713f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f57714g;

        /* renamed from: h */
        public final /* synthetic */ boolean f57715h;

        /* renamed from: i */
        public final /* synthetic */ int f57716i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(float f14, EnumC78664a enumC78664a, boolean z14, Modifier modifier, boolean z15, int i14) {
            super(2);
            this.f57711d = f14;
            this.f57712e = enumC78664a;
            this.f57713f = z14;
            this.f57714g = modifier;
            this.f57715h = z15;
            this.f57716i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18448p.m46203e(this.f57711d, this.f57712e, this.f57713f, this.f57714g, this.f57715h, interfaceC3048a, C53512x1.m167679a(this.f57716i | 1));
        }
    }

    /* compiled from: EGDSCheckbox.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.p$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57717d;

        /* renamed from: e */
        public final /* synthetic */ int f57718e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, int i14) {
            super(2);
            this.f57717d = str;
            this.f57718e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18448p.m46204f(this.f57717d, interfaceC3048a, C53512x1.m167679a(this.f57718e | 1));
        }
    }

    /* compiled from: EGDSCheckbox.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.p$k */
    public static final class k extends Lambda implements Function1<EnumC78664a, Unit> {

        /* renamed from: d */
        public static final k f57719d = new k();

        public k() {
            super(1);
        }

        /* renamed from: a */
        public final void m46225a(@NotNull EnumC78664a it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC78664a enumC78664a) {
            m46225a(enumC78664a);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCheckbox.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lw1/a;", "newState", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw1/a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.p$l */
    public static final class l extends Lambda implements Function1<EnumC78664a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<EnumC78664a> f57720d;

        /* renamed from: e */
        public final /* synthetic */ Function1<EnumC78664a, Unit> f57721e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(InterfaceC53449i1<EnumC78664a> interfaceC53449i1, Function1<? super EnumC78664a, Unit> function1) {
            super(1);
            this.f57720d = interfaceC53449i1;
            this.f57721e = function1;
        }

        /* renamed from: a */
        public final void m46226a(@NotNull EnumC78664a newState) {
            Intrinsics.checkNotNullParameter(newState, "newState");
            this.f57720d.setValue(newState);
            this.f57721e.invoke(newState);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC78664a enumC78664a) {
            m46226a(enumC78664a);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCheckbox.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.p$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57722d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57723e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<EnumC78664a> f57724f;

        /* renamed from: g */
        public final /* synthetic */ boolean f57725g;

        /* renamed from: h */
        public final /* synthetic */ boolean f57726h;

        /* renamed from: i */
        public final /* synthetic */ String f57727i;

        /* renamed from: j */
        public final /* synthetic */ String f57728j;

        /* renamed from: k */
        public final /* synthetic */ String f57729k;

        /* renamed from: l */
        public final /* synthetic */ Function1<EnumC78664a, Unit> f57730l;

        /* renamed from: m */
        public final /* synthetic */ String f57731m;

        /* renamed from: n */
        public final /* synthetic */ int f57732n;

        /* renamed from: o */
        public final /* synthetic */ int f57733o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(String str, Modifier modifier, InterfaceC53449i1<EnumC78664a> interfaceC53449i1, boolean z14, boolean z15, String str2, String str3, String str4, Function1<? super EnumC78664a, Unit> function1, String str5, int i14, int i15) {
            super(2);
            this.f57722d = str;
            this.f57723e = modifier;
            this.f57724f = interfaceC53449i1;
            this.f57725g = z14;
            this.f57726h = z15;
            this.f57727i = str2;
            this.f57728j = str3;
            this.f57729k = str4;
            this.f57730l = function1;
            this.f57731m = str5;
            this.f57732n = i14;
            this.f57733o = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18448p.m46205g(this.f57722d, this.f57723e, this.f57724f, this.f57725g, this.f57726h, this.f57727i, this.f57728j, this.f57729k, this.f57730l, this.f57731m, interfaceC3048a, C53512x1.m167679a(this.f57732n | 1), this.f57733o);
        }
    }

    /* compiled from: EGDSCheckbox.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.p$n */
    public static final class n extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<EnumC78664a, Unit> f57734d;

        /* renamed from: e */
        public final /* synthetic */ EnumC78664a f57735e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(Function1<? super EnumC78664a, Unit> function1, EnumC78664a enumC78664a) {
            super(0);
            this.f57734d = function1;
            this.f57735e = enumC78664a;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f57734d.invoke(C18448p.m46219u(this.f57735e));
        }
    }

    /* compiled from: EGDSCheckbox.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.p$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC78664a f57736d;

        /* renamed from: e */
        public final /* synthetic */ String f57737e;

        /* renamed from: f */
        public final /* synthetic */ String f57738f;

        /* renamed from: g */
        public final /* synthetic */ boolean f57739g;

        /* renamed from: h */
        public final /* synthetic */ String f57740h;

        /* renamed from: i */
        public final /* synthetic */ String f57741i;

        /* renamed from: j */
        public final /* synthetic */ boolean f57742j;

        /* renamed from: k */
        public final /* synthetic */ String f57743k;

        /* compiled from: EGDSCheckbox.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.p$o$a */
        public static final class a extends Lambda implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final a f57744d = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final void m46227a(@NotNull C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15787c());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m46227a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: EGDSCheckbox.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.p$o$b */
        public static final class b extends Lambda implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f57745d;

            /* renamed from: e */
            public final /* synthetic */ float f57746e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C3662g c3662g, float f14) {
                super(1);
                this.f57745d = c3662g;
                this.f57746e = f14;
            }

            /* renamed from: a */
            public final void m46228a(@NotNull C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f57745d.getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f57745d.getStart(), this.f57746e, 0.0f, 4, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f57745d.getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
                constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m46228a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.expediagroup.egds.components.core.composables.p$o$c */
        public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f57747d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C3673l0 c3673l0) {
                super(1);
                this.f57747d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f57747d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.expediagroup.egds.components.core.composables.p$o$d */
        public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f57748d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f57749e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f57750f;

            /* renamed from: g */
            public final /* synthetic */ EnumC78664a f57751g;

            /* renamed from: h */
            public final /* synthetic */ String f57752h;

            /* renamed from: i */
            public final /* synthetic */ String f57753i;

            /* renamed from: j */
            public final /* synthetic */ boolean f57754j;

            /* renamed from: k */
            public final /* synthetic */ String f57755k;

            /* renamed from: l */
            public final /* synthetic */ String f57756l;

            /* renamed from: m */
            public final /* synthetic */ boolean f57757m;

            /* renamed from: n */
            public final /* synthetic */ String f57758n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, EnumC78664a enumC78664a, String str, String str2, boolean z14, String str3, String str4, boolean z15, String str5) {
                super(2);
                this.f57749e = constraintLayoutScope;
                this.f57750f = function0;
                this.f57751g = enumC78664a;
                this.f57752h = str;
                this.f57753i = str2;
                this.f57754j = z14;
                this.f57755k = str3;
                this.f57756l = str4;
                this.f57757m = z15;
                this.f57758n = str5;
                this.f57748d = i14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                String str;
                if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                int helpersHashCode = this.f57749e.getHelpersHashCode();
                this.f57749e.mo15579m();
                ConstraintLayoutScope constraintLayoutScope = this.f57749e;
                interfaceC3048a.mo12271u(-1957692972);
                ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
                C3662g c3662gM15583a = c3648aM15582q.m15583a();
                C3662g c3662gM15584b = c3648aM15582q.m15584b();
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                float fM134762p = C42759h.m134762p(c18518c.m48298Y0(interfaceC3048a, i15) + c18518c.m48112A5(interfaceC3048a, i15));
                Modifier.Companion companion = Modifier.INSTANCE;
                C18448p.m46201c(constraintLayoutScope.m15580o(companion, c3662gM15583a, a.f57744d), this.f57751g, this.f57752h, this.f57753i, this.f57754j, this.f57755k, this.f57756l, fM134762p, this.f57757m, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12271u(1322342209);
                String str2 = this.f57758n;
                if ((str2 != null && str2.length() != 0) || ((str = this.f57756l) != null && str.length() != 0)) {
                    interfaceC3048a.mo12271u(1322347519);
                    boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12277w(fM134762p);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new b(c3662gM15583a, fM134762p);
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O);
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 48);
                    int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15580o);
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
                    interfaceC3048a.mo12271u(1289699817);
                    String str3 = this.f57758n;
                    if (str3 != null && str3.length() != 0) {
                        C18448p.m46199a(this.f57758n, interfaceC3048a, 0);
                    }
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(1289704119);
                    String str4 = this.f57756l;
                    if (str4 != null && str4.length() != 0) {
                        C18448p.m46200b(this.f57756l, interfaceC3048a, 0);
                    }
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12244l();
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12262r();
                if (this.f57749e.getHelpersHashCode() != helpersHashCode) {
                    this.f57750f.invoke();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(EnumC78664a enumC78664a, String str, String str2, boolean z14, String str3, String str4, boolean z15, String str5) {
            super(2);
            this.f57736d = enumC78664a;
            this.f57737e = str;
            this.f57738f = str2;
            this.f57739g = z14;
            this.f57740h = str3;
            this.f57741i = str4;
            this.f57742j = z15;
            this.f57743k = str5;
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
                C3049b.m12472S(-1583852992, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSCheckbox.<anonymous> (EGDSCheckbox.kt:195)");
            }
            Modifier modifierM7565I = C2043r1.m7565I(C2043r1.m7561E(C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 1, null), null, false, 3, null), null, false, 3, null);
            EnumC78664a enumC78664a = this.f57736d;
            String str = this.f57737e;
            String str2 = this.f57738f;
            boolean z14 = this.f57739g;
            String str3 = this.f57740h;
            String str4 = this.f57741i;
            boolean z15 = this.f57742j;
            String str5 = this.f57743k;
            interfaceC3048a.mo12197N(-270267587);
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM7565I, false, new c(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new d(constraintLayoutScope, 0, pairM15574j.m122968b(), enumC78664a, str, str2, z14, str3, str4, z15, str5)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSCheckbox.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.p$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57759d;

        /* renamed from: e */
        public final /* synthetic */ EnumC78664a f57760e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EnumC78664a, Unit> f57761f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f57762g;

        /* renamed from: h */
        public final /* synthetic */ boolean f57763h;

        /* renamed from: i */
        public final /* synthetic */ boolean f57764i;

        /* renamed from: j */
        public final /* synthetic */ String f57765j;

        /* renamed from: k */
        public final /* synthetic */ String f57766k;

        /* renamed from: l */
        public final /* synthetic */ String f57767l;

        /* renamed from: m */
        public final /* synthetic */ String f57768m;

        /* renamed from: n */
        public final /* synthetic */ int f57769n;

        /* renamed from: o */
        public final /* synthetic */ int f57770o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(String str, EnumC78664a enumC78664a, Function1<? super EnumC78664a, Unit> function1, Modifier modifier, boolean z14, boolean z15, String str2, String str3, String str4, String str5, int i14, int i15) {
            super(2);
            this.f57759d = str;
            this.f57760e = enumC78664a;
            this.f57761f = function1;
            this.f57762g = modifier;
            this.f57763h = z14;
            this.f57764i = z15;
            this.f57765j = str2;
            this.f57766k = str3;
            this.f57767l = str4;
            this.f57768m = str5;
            this.f57769n = i14;
            this.f57770o = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18448p.m46206h(this.f57759d, this.f57760e, this.f57761f, this.f57762g, this.f57763h, this.f57764i, this.f57765j, this.f57766k, this.f57767l, this.f57768m, interfaceC3048a, C53512x1.m167679a(this.f57769n | 1), this.f57770o);
        }
    }

    /* compiled from: EGDSCheckbox.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.p$q */
    public /* synthetic */ class q {

        /* renamed from: a */
        public static final /* synthetic */ int[] f57771a;

        static {
            int[] iArr = new int[EnumC78664a.values().length];
            try {
                iArr[EnumC78664a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC78664a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC78664a.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f57771a = iArr;
        }
    }

    /* renamed from: a */
    public static final void m46199a(String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1371010538);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1371010538, i15, -1, "com.expediagroup.egds.components.core.composables.CheckboxDescription (EGDSCheckbox.kt:461)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7565I(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12808k(), false, 2, null), 0.0f, C18518c.f60317a.m48267U0(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "checkboxDescription"), C36492a.f139964a.m109033c(interfaceC3048aMo12172C, 6), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228518r(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, i15 & 14, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(str, i14));
        }
    }

    /* renamed from: b */
    public static final void m46200b(@NotNull String error, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(error, "error");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(491113246);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(error) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(491113246, i15, -1, "com.expediagroup.egds.components.core.composables.CheckboxError (EGDSCheckbox.kt:475)");
            }
            C31808e.m94417a(C1998d1.m7352o(C2043r1.m7565I(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12808k(), false, 2, null), 0.0f, C18518c.f60317a.m48275V0(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), C76975c.m241308e(2042523025, true, new b(error), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(error, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f5  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46201c(androidx.compose.p019ui.Modifier r22, p689w1.EnumC78664a r23, java.lang.String r24, java.lang.String r25, boolean r26, java.lang.String r27, java.lang.String r28, float r29, boolean r30, androidx.compose.runtime.InterfaceC3048a r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18448p.m46201c(androidx.compose.ui.Modifier, w1.a, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, float, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final void m46202d(String str, boolean z14, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-260053871);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-260053871, i15, -1, "com.expediagroup.egds.components.core.composables.CheckboxLabelWithRequiredIndicator (EGDSCheckbox.kt:399)");
            }
            C72522f c72522f = C72522f.f292892a;
            int i16 = C72522f.f292893b;
            TextStyle textStyleM228522t = c72522f.m228522t(interfaceC3048aMo12172C, i16);
            C36492a c36492a = C36492a.f139964a;
            TextStyle textStyleM257796c = TextStyle.m257796c(textStyleM228522t, c36492a.m109036f(interfaceC3048aMo12172C, 6), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, C7835a.m32276b(), null, 0, 0, null, 16252926, null);
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(991018645);
                interfaceC3048aMo12172C.mo12271u(1833085303);
                C81400d.a aVar = new C81400d.a(str);
                aVar.m257444c(textStyleM257796c.getSpanStyle(), 0, str.length());
                aVar.m257448g("*");
                long jM178521b = C57259a.m178521b(C18376R.dimen.checkbox__required_indicator__spacing_between, interfaceC3048aMo12172C, 0);
                TextStyle textStyleM228524u = c72522f.m228524u(interfaceC3048aMo12172C, i16);
                long jM109037g = c36492a.m109037g(interfaceC3048aMo12172C, 6);
                C42774w.m134872b(jM178521b);
                aVar.m257444c(TextStyle.m257796c(textStyleM228524u, jM109037g, 0L, null, null, null, null, null, C42774w.m134879i(C42773v.m134864f(jM178521b), (float) (C42773v.m134866h(jM178521b) * 1.5d)), null, null, null, 0L, null, null, null, 0, 0, 0L, null, C7835a.m32276b(), null, 0, 0, null, 16252798, null).getSpanStyle(), str.length(), aVar.m257451j());
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10604c(aVar.m257458q(), C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7565I(modifier, InterfaceC3070c.INSTANCE.m12808k(), false, 2, null), C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), "checkboxLabel"), 0L, 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0L, 0, false, 0, 0, null, null, null, interfaceC3048a2, 0, 0, 261628);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(991970562);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(str, C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7565I(modifier, InterfaceC3070c.INSTANCE.m12808k(), false, 2, null), C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), "checkboxLabel"), 0L, 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0L, 0, false, 0, 0, null, textStyleM257796c, interfaceC3048a2, i15 & 14, 0, 65020);
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(str, z14, modifier, i14));
        }
    }

    /* renamed from: e */
    public static final void m46203e(float f14, EnumC78664a enumC78664a, boolean z14, Modifier modifier, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(4635300);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC78664a) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 2048 : 1024;
        }
        if ((57344 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((46811 & i15) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(4635300, i15, -1, "com.expediagroup.egds.components.core.composables.CheckboxSelector (EGDSCheckbox.kt:274)");
            }
            RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(C18518c.f60317a.m48259T0(interfaceC3048aMo12172C, C18518c.f60318b));
            C36492a c36492a = C36492a.f139964a;
            int i16 = i15 >> 3;
            int i17 = i16 & 14;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2774l3.m10993a(C2043r1.m7587v(modifier, f14), roundedCornerShapeM8720d, c36492a.m109031a(enumC78664a, interfaceC3048aMo12172C, i17 | 48), 0L, C1962k.m7183a(m46216r(enumC78664a, z14, z15, interfaceC3048aMo12172C, ((i15 >> 6) & 896) | (i16 & WebSocketProtocol.PAYLOAD_SHORT)), c36492a.m109032b(enumC78664a, z14, interfaceC3048aMo12172C, i17 | 384 | (i16 & 112))), 0.0f, C76975c.m241308e(-1959274776, true, new h(enumC78664a), interfaceC3048aMo12172C, 54), interfaceC3048a2, 1572864, 40);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(f14, enumC78664a, z14, modifier, z15, i14));
        }
    }

    /* renamed from: f */
    public static final void m46204f(String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(705557427);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(705557427, i15, -1, "com.expediagroup.egds.components.core.composables.CheckboxSuffix (EGDSCheckbox.kt:492)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C3519q2.m15206a(C2043r1.m7565I(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12807j(), false, 2, null), "checkboxSuffix"), C36492a.f139964a.m109038h(interfaceC3048aMo12172C, 6), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99526b()), 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228526v(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, (i15 & 14) | 48, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j(str, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0127  */
    @kotlin.Deprecated
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46205g(@org.jetbrains.annotations.NotNull java.lang.String r29, androidx.compose.p019ui.Modifier r30, kotlin.InterfaceC53449i1<p689w1.EnumC78664a> r31, boolean r32, boolean r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, kotlin.jvm.functions.Function1<? super p689w1.EnumC78664a, kotlin.Unit> r37, java.lang.String r38, androidx.compose.runtime.InterfaceC3048a r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 595
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18448p.m46205g(java.lang.String, androidx.compose.ui.Modifier, n0.i1, boolean, boolean, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0125  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46206h(@org.jetbrains.annotations.NotNull java.lang.String r29, @org.jetbrains.annotations.NotNull p689w1.EnumC78664a r30, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super p689w1.EnumC78664a, kotlin.Unit> r31, androidx.compose.p019ui.Modifier r32, boolean r33, boolean r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, androidx.compose.runtime.InterfaceC3048a r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 695
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18448p.m46206h(java.lang.String, w1.a, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Modifier m46215q(Modifier modifier, long j14, float f14, InterfaceC42755d interfaceC42755d) {
        return C2066z0.m7644e(modifier, 0.0f, C42759h.m134762p(C36378g.m108774a(j14, interfaceC42755d) - C42759h.m134762p(f14 / 2.0f)), 1, null);
    }

    /* renamed from: r */
    public static final float m46216r(EnumC78664a enumC78664a, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48305Z0;
        interfaceC3048a.mo12271u(784027984);
        if (C3049b.m12463J()) {
            C3049b.m12472S(784027984, i14, -1, "com.expediagroup.egds.components.core.composables.checkboxBorderWidth (EGDSCheckbox.kt:509)");
        }
        boolean z16 = enumC78664a != EnumC78664a.Off;
        if (z15 && z16) {
            interfaceC3048a.mo12271u(1304770704);
            fM48305Z0 = C18518c.f60317a.m48251S0(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else if (z16) {
            interfaceC3048a.mo12271u(1793242055);
            if (z14) {
                interfaceC3048a.mo12271u(1793271846);
                fM48305Z0 = C18518c.f60317a.m48291X0(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1793352260);
                fM48305Z0 = C18518c.f60317a.m48283W0(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(1304779827);
            fM48305Z0 = C18518c.f60317a.m48313a1(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1793520714);
            fM48305Z0 = C18518c.f60317a.m48305Z0(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48305Z0;
    }

    /* renamed from: s */
    public static final AbstractC31158c m46217s(EnumC78664a enumC78664a, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC31158c abstractC31158cM48565m;
        interfaceC3048a.mo12271u(-1808373915);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1808373915, i14, -1, "com.expediagroup.egds.components.core.composables.getCheckboxIconPainter (EGDSCheckbox.kt:529)");
        }
        if (EnumC78664a.Indeterminate == enumC78664a) {
            interfaceC3048a.mo12271u(-588888225);
            abstractC31158cM48565m = C18522g.f60324a.m48542K(interfaceC3048a, C18522g.f60325b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-588846592);
            abstractC31158cM48565m = C18522g.f60324a.m48565m(interfaceC3048a, C18522g.f60325b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC31158cM48565m;
    }

    /* renamed from: t */
    public static final String m46218t(String str, String str2, boolean z14, Context context, String str3) {
        String string = z14 ? context.getString(C18376R.string.required_content_description) : "";
        Intrinsics.m123812g(string);
        if (str3 != null && str3.length() != 0) {
            return str3 + " " + string;
        }
        if (str.length() > 0) {
            str = str + ",";
        }
        if (string.length() > 0) {
            string = string + TypeaheadConstants.DOT_VALUE;
        }
        List listM123530q = C41063f.m123530q(str, string, C36372a.f139655a.m108746a(str2));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM123530q) {
            if (((CharSequence) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.m123302E0(arrayList, " ", null, null, 0, null, null, 62, null);
    }

    @NotNull
    /* renamed from: u */
    public static final EnumC78664a m46219u(@NotNull EnumC78664a currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        int i14 = q.f57771a[currentState.ordinal()];
        if (i14 == 1) {
            return EnumC78664a.Off;
        }
        if (i14 == 2) {
            return EnumC78664a.On;
        }
        if (i14 == 3) {
            return EnumC78664a.Off;
        }
        throw new NoWhenBranchMatchedException();
    }
}
