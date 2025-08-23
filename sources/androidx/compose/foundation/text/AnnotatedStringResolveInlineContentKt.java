package androidx.compose.foundation.text;

import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p724x1.C81400d;
import p724x1.Placeholder;

/* compiled from: AnnotatedStringResolveInlineContent.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\u001aa\u0010\r\u001a:\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t0\u0006\u0012 \u0012\u001e\u0012\u001a\u0012\u0018\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n0\u0007j\u0002`\f0\u00060\u0005*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a;\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00002\"\u0010\u0013\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n0\u0007j\u0002`\f0\u0006H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\"L\u0010\u0017\u001a:\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t0\u0006\u0012 \u0012\u001e\u0012\u001a\u0012\u0018\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n0\u0007j\u0002`\f0\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016*0\b\u0000\u0010\u0018\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n0\u00072\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n0\u0007*\u0018\b\u0000\u0010\u0019\"\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\u001a"}, m122960d2 = {"Lx1/d;", "", "", "Landroidx/compose/foundation/text/m;", "inlineContent", "Lkotlin/Pair;", "", "Lx1/d$c;", "Lx1/x;", "Landroidx/compose/foundation/text/PlaceholderRange;", "Lkotlin/Function1;", "", "Landroidx/compose/foundation/text/InlineContentRange;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx1/d;Ljava/util/Map;)Lkotlin/Pair;", "", "b", "(Lx1/d;)Z", TextNodeElement.JSON_PROPERTY_TEXT, "inlineContents", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lkotlin/Pair;", "EmptyInlineContent", "InlineContentRange", "PlaceholderRange", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class AnnotatedStringResolveInlineContentKt {

    /* renamed from: a */
    @NotNull
    public static final Pair<List<C81400d.Range<Placeholder>>, List<C81400d.Range<Function3<String, InterfaceC3048a, Integer, Unit>>>> f11777a = new Pair<>(C41063f.m123527n(), C41063f.m123527n());

    /* compiled from: AnnotatedStringResolveInlineContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.AnnotatedStringResolveInlineContentKt$a */
    public static final class C2333a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C81400d f11780d;

        /* renamed from: e */
        public final /* synthetic */ List<C81400d.Range<Function3<String, InterfaceC3048a, Integer, Unit>>> f11781e;

        /* renamed from: f */
        public final /* synthetic */ int f11782f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2333a(C81400d c81400d, List<C81400d.Range<Function3<String, InterfaceC3048a, Integer, Unit>>> list, int i14) {
            super(2);
            this.f11780d = c81400d;
            this.f11781e = list;
            this.f11782f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            AnnotatedStringResolveInlineContentKt.m8758a(this.f11780d, this.f11781e, interfaceC3048a, C53512x1.m167679a(this.f11782f | 1));
        }
    }

    /* renamed from: a */
    public static final void m8758a(@NotNull C81400d c81400d, @NotNull List<C81400d.Range<Function3<String, InterfaceC3048a, Integer, Unit>>> list, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1794596951);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(c81400d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1794596951, i15, -1, "androidx.compose.foundation.text.InlineChildren (AnnotatedStringResolveInlineContent.kt:73)");
            }
            int size = list.size();
            int i16 = 0;
            int i17 = 0;
            while (i17 < size) {
                C81400d.Range<Function3<String, InterfaceC3048a, Integer, Unit>> range = list.get(i17);
                Function3<String, InterfaceC3048a, Integer, Unit> function3M257462a = range.m257462a();
                int start = range.getStart();
                int end = range.getEnd();
                AnnotatedStringResolveInlineContentKt$InlineChildren$1$2 annotatedStringResolveInlineContentKt$InlineChildren$1$2 = new InterfaceC3321k0() { // from class: androidx.compose.foundation.text.AnnotatedStringResolveInlineContentKt$InlineChildren$1$2

                    /* compiled from: AnnotatedStringResolveInlineContent.kt */
                    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                    @SourceDebugExtension
                    /* renamed from: androidx.compose.foundation.text.AnnotatedStringResolveInlineContentKt$InlineChildren$1$2$a */
                    public static final class C2332a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                        /* renamed from: d */
                        public final /* synthetic */ List<AbstractC3298c1> f11779d;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        public C2332a(List<? extends AbstractC3298c1> list) {
                            super(1);
                            this.f11779d = list;
                        }

                        /* renamed from: a */
                        public final void m8761a(@NotNull AbstractC3298c1.a aVar) {
                            List<AbstractC3298c1> list = this.f11779d;
                            int size = list.size();
                            for (int i14 = 0; i14 < size; i14++) {
                                AbstractC3298c1.a.m14006m(aVar, list.get(i14), 0, 0, 0.0f, 4, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                            m8761a(aVar);
                            return Unit.f159932a;
                        }
                    }

                    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
                    @NotNull
                    /* renamed from: c */
                    public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list2, long j14) {
                        ArrayList arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i18 = 0; i18 < size2; i18++) {
                            arrayList.add(list2.get(i18).mo14089Y0(j14));
                        }
                        return InterfaceC3327m0.m14130T0(interfaceC3327m0, C42753b.m134727l(j14), C42753b.m134726k(j14), null, new C2332a(arrayList), 4, null);
                    }
                };
                Modifier.Companion companion = Modifier.INSTANCE;
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, i16);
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
                int i18 = i16;
                C53451i3.m167457c(interfaceC3048aM167455a, annotatedStringResolveInlineContentKt$InlineChildren$1$2, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                function3M257462a.invoke(c81400d.subSequence(start, end).getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String(), interfaceC3048aMo12172C, Integer.valueOf(i18));
                interfaceC3048aMo12172C.mo12244l();
                i17++;
                i16 = i18;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new C2333a(c81400d, list, i14));
        }
    }

    /* renamed from: b */
    public static final boolean m8759b(@NotNull C81400d c81400d) {
        return c81400d.m257438p("androidx.compose.foundation.text.inlineContent", 0, c81400d.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String().length());
    }

    @NotNull
    /* renamed from: c */
    public static final Pair<List<C81400d.Range<Placeholder>>, List<C81400d.Range<Function3<String, InterfaceC3048a, Integer, Unit>>>> m8760c(@NotNull C81400d c81400d, Map<String, C2574m> map) {
        if (map == null || map.isEmpty()) {
            return f11777a;
        }
        List<C81400d.Range<String>> listM257432j = c81400d.m257432j("androidx.compose.foundation.text.inlineContent", 0, c81400d.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String().length());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = listM257432j.size();
        for (int i14 = 0; i14 < size; i14++) {
            C81400d.Range<String> range = listM257432j.get(i14);
            C2574m c2574m = map.get(range.m257467g());
            if (c2574m != null) {
                arrayList.add(new C81400d.Range(c2574m.getPlaceholder(), range.m257468h(), range.m257466f()));
                arrayList2.add(new C81400d.Range(c2574m.m9828a(), range.m257468h(), range.m257466f()));
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }
}
