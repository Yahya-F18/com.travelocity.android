package kotlin;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18522g;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import ef3.C24697a;
import ef3.EGDSTeamTypeaheadCustomDefaultAttributes;
import ef3.EGDSTeamTypeaheadCustomList;
import ef3.EGDSTeamTypeaheadCustomListItem;
import ef3.EGDSTeamTypeaheadCustomNestedListItem;
import ef3.EmptyResultAttributes;
import ef3.InterfaceC24699c;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import pc3.EnumC59867a;
import zc3.AbstractC87105b;

/* compiled from: EGDSTeamTypeaheadCustom.kt */
@Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: bf3.a */
/* loaded from: classes9.dex */
public final class C6469a {

    /* renamed from: a */
    @NotNull
    public static final C6469a f33662a = new C6469a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f33663b = C76975c.m241306c(-398462217, false, a.f33665d);

    /* renamed from: c */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f33664c = C76975c.m241306c(1705971872, false, b.f33666d);

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.a$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f33665d = new a();

        public a() {
            super(2);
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
                C3049b.m12472S(-398462217, i14, -1, "com.expediagroup.egds.components.search_experience.composables.ComposableSingletons$EGDSTeamTypeaheadCustomKt.lambda-1.<anonymous> (EGDSTeamTypeaheadCustom.kt:1032)");
            }
            C18470y.m46502c(C18522g.f60324a.m48568p(interfaceC3048a, C18522g.f60325b), EnumC59867a.f237976g, C24697a.f88182a.m73032c(interfaceC3048a, 6), null, C71330i.m223057b(C18376R.string.clear_text_input_cont_desc, interfaceC3048a, 0), interfaceC3048a, 56, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: bf3.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f33666d = new b();

        /* compiled from: EGDSTeamTypeaheadCustom.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: bf3.a$b$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f33667d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                super(0);
                this.f33667d = interfaceC53449i1;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                b.m28076i(this.f33667d, !b.m28075h(r1));
            }
        }

        /* compiled from: EGDSTeamTypeaheadCustom.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: bf3.a$b$b, reason: collision with other inner class name */
        public static final class C89323b extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f33668d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89323b(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                super(0);
                this.f33668d = interfaceC53449i1;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                b.m28076i(this.f33668d, false);
            }
        }

        /* compiled from: EGDSTeamTypeaheadCustom.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: bf3.a$b$c */
        public static final class c extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f33669d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                super(0);
                this.f33669d = interfaceC53449i1;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                b.m28076i(this.f33669d, false);
            }
        }

        /* compiled from: EGDSTeamTypeaheadCustom.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lef3/c;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lef3/c;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: bf3.a$b$d */
        public static final class d extends Lambda implements Function1<InterfaceC24699c, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f33670d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                super(1);
                this.f33670d = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m28077a(@NotNull InterfaceC24699c it) {
                Intrinsics.checkNotNullParameter(it, "it");
                b.m28076i(this.f33670d, false);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC24699c interfaceC24699c) {
                m28077a(interfaceC24699c);
                return Unit.f159932a;
            }
        }

        /* compiled from: EGDSTeamTypeaheadCustom.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lef3/c;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lef3/c;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: bf3.a$b$e */
        public static final class e extends Lambda implements Function1<InterfaceC24699c, Unit> {

            /* renamed from: d */
            public static final e f33671d = new e();

            public e() {
                super(1);
            }

            /* renamed from: a */
            public final void m28078a(@NotNull InterfaceC24699c it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC24699c interfaceC24699c) {
                m28078a(interfaceC24699c);
                return Unit.f159932a;
            }
        }

        /* compiled from: EGDSTeamTypeaheadCustom.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: bf3.a$b$f */
        public static final class f extends Lambda implements Function1<String, Unit> {

            /* renamed from: d */
            public static final f f33672d = new f();

            public f() {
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

        /* compiled from: EGDSTeamTypeaheadCustom.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lef3/c;", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lef3/c;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: bf3.a$b$g */
        public static final class g extends Lambda implements Function2<InterfaceC24699c, Integer, Unit> {

            /* renamed from: d */
            public static final g f33673d = new g();

            public g() {
                super(2);
            }

            /* renamed from: a */
            public final void m28079a(@NotNull InterfaceC24699c interfaceC24699c, int i14) {
                Intrinsics.checkNotNullParameter(interfaceC24699c, "<anonymous parameter 0>");
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC24699c interfaceC24699c, Integer num) {
                m28079a(interfaceC24699c, num.intValue());
                return Unit.f159932a;
            }
        }

        public b() {
            super(2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final boolean m28075h(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final void m28076i(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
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
                C3049b.m12472S(1705971872, i14, -1, "com.expediagroup.egds.components.search_experience.composables.ComposableSingletons$EGDSTeamTypeaheadCustomKt.lambda-2.<anonymous> (EGDSTeamTypeaheadCustom.kt:1621)");
            }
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
            interfaceC3048a.mo12271u(1768717424);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            AbstractC87105b.c cVar = AbstractC87105b.c.f360156b;
            interfaceC3048a.mo12271u(1768724192);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new a(interfaceC53449i1);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C18439k0.m46043b("Trigger SearchLocation", null, null, cVar, true, (Function0) objMo12199O2, null, false, null, null, interfaceC3048a, 224262, 966);
            List listM123518e = C41062e.m123518e(new EGDSTeamTypeaheadCustomList("Title", C41063f.m123530q(new EGDSTeamTypeaheadCustomListItem("Paris", null, false, null, null, 30, null), new EGDSTeamTypeaheadCustomListItem("Rome", "Italy", false, null, C41063f.m123530q(new EGDSTeamTypeaheadCustomNestedListItem("Pantheon", "Rome", false, null, 12, null), new EGDSTeamTypeaheadCustomNestedListItem("Colosseum", "Rome", false, null, 12, null)), 12, null)), C18376R.drawable.icon__place, null, "Icon", 8, null));
            EGDSTeamTypeaheadCustomDefaultAttributes eGDSTeamTypeaheadCustomDefaultAttributes = new EGDSTeamTypeaheadCustomDefaultAttributes("Where are you going?", TypeaheadConstants.MY_LOCATION_TEXT, "Selected Items", "Google Attribution Enabled", new EmptyResultAttributes(C18376R.drawable.icon__search, "Search by destination, accomodations, or landmark", "No Results yet!.", "Tell us where you'd like to go"));
            boolean zM28075h = m28075h(interfaceC53449i1);
            interfaceC3048a.mo12271u(1768780109);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new C89323b(interfaceC53449i1);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            Function0 function0 = (Function0) objMo12199O3;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1768785613);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == companion3.m12453a()) {
                objMo12199O4 = new c(interfaceC53449i1);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            Function0 function02 = (Function0) objMo12199O4;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1768782125);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (objMo12199O5 == companion3.m12453a()) {
                objMo12199O5 = new d(interfaceC53449i1);
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            C6474f.m28166c(listM123518e, eGDSTeamTypeaheadCustomDefaultAttributes, function0, function02, (Function1) objMo12199O5, e.f33671d, null, null, zM28075h, false, f.f33672d, false, null, null, false, false, g.f33673d, interfaceC3048a, 224648, 1572870, 64192);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m28072a() {
        return f33663b;
    }
}
