package com.expediagroup.egds.components.core.composables.sheet;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: FullScreenOverlay.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\u0006\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\bH\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lkotlin/Function0;", "", "onBackPressed", "", "insetPaddingEnabled", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Landroid/content/Context;", "Landroid/app/Activity;", "b", "(Landroid/content/Context;)Landroid/app/Activity;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.sheet.a */
/* loaded from: classes7.dex */
public final class C18459a {

    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.sheet.a$a */
    public static final class a extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ EGDSFullScreenOverlay f58180d;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"com/expediagroup/egds/components/core/composables/sheet/a$a$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.expediagroup.egds.components.core.composables.sheet.a$a$a, reason: collision with other inner class name */
        public static final class C89586a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ EGDSFullScreenOverlay f58181a;

            public C89586a(EGDSFullScreenOverlay eGDSFullScreenOverlay) {
                this.f58181a = eGDSFullScreenOverlay;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f58181a.m46389b();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EGDSFullScreenOverlay eGDSFullScreenOverlay) {
            super(1);
            this.f58180d = eGDSFullScreenOverlay;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            this.f58180d.m46392e();
            return new C89586a(this.f58180d);
        }
    }

    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.sheet.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f58182d;

        /* renamed from: e */
        public final /* synthetic */ boolean f58183e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f58184f;

        /* renamed from: g */
        public final /* synthetic */ int f58185g;

        /* renamed from: h */
        public final /* synthetic */ int f58186h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function0<Unit> function0, boolean z14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f58182d = function0;
            this.f58183e = z14;
            this.f58184f = function2;
            this.f58185g = i14;
            this.f58186h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18459a.m46394a(this.f58182d, this.f58183e, this.f58184f, interfaceC3048a, C53512x1.m167679a(this.f58185g | 1), this.f58186h);
        }
    }

    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.sheet.a$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f58187d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f58187d = function2;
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
                C3049b.m12472S(-677306965, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.FullScreenOverlay.<anonymous>.<anonymous>.<anonymous> (FullScreenOverlay.kt:68)");
            }
            this.f58187d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: a */
    public static final void m46394a(@NotNull Function0<Unit> onBackPressed, boolean z14, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1426691099);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(onBackPressed) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(content) ? 256 : 128;
        }
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                z14 = true;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1426691099, i16, -1, "com.expediagroup.egds.components.core.composables.sheet.FullScreenOverlay (FullScreenOverlay.kt:61)");
            }
            View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            AbstractC3050c abstractC3050cM167448d = C53447i.m167448d(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(1026887486);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            Object obj = objMo12199O;
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                EGDSFullScreenOverlay eGDSFullScreenOverlay = new EGDSFullScreenOverlay(view, onBackPressed, z14);
                eGDSFullScreenOverlay.m46391d(abstractC3050cM167448d, C76975c.m241306c(-677306965, true, new c(content)));
                interfaceC3048aMo12172C.mo12187I(eGDSFullScreenOverlay);
                obj = eGDSFullScreenOverlay;
            }
            EGDSFullScreenOverlay eGDSFullScreenOverlay2 = (EGDSFullScreenOverlay) obj;
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(eGDSFullScreenOverlay2, new a(eGDSFullScreenOverlay2), interfaceC3048aMo12172C, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        boolean z15 = z14;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(onBackPressed, z15, content, i14, i15));
        }
    }

    /* renamed from: b */
    public static final Activity m46395b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(context, "getBaseContext(...)");
        }
        return null;
    }
}
