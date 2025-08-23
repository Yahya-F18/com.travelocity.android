package com.expediagroup.egds.components.core.composables;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18516a;
import db3.C21585p;
import db3.EGDSColorTheme;
import jr3.C37921a;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: EGDSLoadingBar.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a1\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\u000b\u001a\u0019\u0010\r\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "progress", "", "contentDescription", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/lang/Float;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/graphics/Color;", "d", "(Landroidx/compose/runtime/a;I)J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "(Ljava/lang/Float;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.d0 */
/* loaded from: classes7.dex */
public final class C18419d0 {

    /* compiled from: EGDSLoadingBar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.d0$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56577d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(1);
            this.f56577d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, this.f56577d);
        }
    }

    /* compiled from: EGDSLoadingBar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.d0$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56578d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(1);
            this.f56578d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, this.f56578d);
        }
    }

    /* compiled from: EGDSLoadingBar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.d0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f56579d;

        /* renamed from: e */
        public final /* synthetic */ Float f56580e;

        /* renamed from: f */
        public final /* synthetic */ String f56581f;

        /* renamed from: g */
        public final /* synthetic */ int f56582g;

        /* renamed from: h */
        public final /* synthetic */ int f56583h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Modifier modifier, Float f14, String str, int i14, int i15) {
            super(2);
            this.f56579d = modifier;
            this.f56580e = f14;
            this.f56581f = str;
            this.f56582g = i14;
            this.f56583h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18419d0.m45841a(this.f56579d, this.f56580e, this.f56581f, interfaceC3048a, C53512x1.m167679a(this.f56582g | 1), this.f56583h);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45841a(androidx.compose.p019ui.Modifier r19, java.lang.Float r20, java.lang.String r21, androidx.compose.runtime.InterfaceC3048a r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18419d0.m45841a(androidx.compose.ui.Modifier, java.lang.Float, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final String m45842b(Float f14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String strM223057b;
        interfaceC3048a.mo12271u(-84980734);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-84980734, i14, -1, "com.expediagroup.egds.components.core.composables.getDefaultLoadingBarContentDescription (EGDSLoadingBar.kt:73)");
        }
        if (f14 != null) {
            interfaceC3048a.mo12271u(801489222);
            strM223057b = C37921a.m113651c((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), C18376R.string.loading_bar_determinate_cont_desc_TEMPLATE).m113662l("progress", String.valueOf((int) (f14.floatValue() * 100))).m113657b().toString();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(801759883);
            strM223057b = C71330i.m223057b(C18376R.string.loading_bar_indeterminate_cont_desc, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    /* renamed from: c */
    public static final long m45843c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1959228195);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1959228195, i14, -1, "com.expediagroup.egds.components.core.composables.loadingBarBackgroundColor (EGDSLoadingBar.kt:69)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(Color.m13120n(eGDSColorTheme.getSurface(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null)) : null;
        long jM46934Hh = colorM13116j == null ? C18516a.f60310a.m46934Hh(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM46934Hh;
    }

    /* renamed from: d */
    public static final long m45844d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(2018846926);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2018846926, i14, -1, "com.expediagroup.egds.components.core.composables.loadingBarFilLColor (EGDSLoadingBar.kt:65)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getPrimary()) : null;
        long jM46960Ih = colorM13116j == null ? C18516a.f60310a.m46960Ih(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM46960Ih;
    }
}
