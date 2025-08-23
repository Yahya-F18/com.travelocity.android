package p667v9;

import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C33721b0;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p636u9.C75082d;
import p636u9.EnumC75085g;
import p636u9.ShowkaseBrowserComponent;
import p636u9.ShowkaseBrowserScreenMetadata;
import p658v0.C76975c;

/* compiled from: ShowkaseComponentsInAGroupScreen.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u001a?\u0010\u000b\u001a\u00020\n2\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\r\u001a\u00020\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a1\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"", "", "", "Lu9/b;", "groupedComponentMap", "Ln0/i1;", "Lu9/c;", "showkaseBrowserScreenMetadata", "Li7/b0;", "navController", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;Ln0/i1;Li7/b0;Landroidx/compose/runtime/a;I)V", "d", "(Ln0/i1;Li7/b0;)V", "list", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Ln0/i1;)Ljava/util/List;", "showkase_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v9.o */
/* loaded from: classes12.dex */
public final class C77431o {

    /* compiled from: ShowkaseComponentsInAGroupScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v9.o$a */
    public static final class a extends Lambda implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ShowkaseBrowserComponent> f314821d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314822e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314823f;

        /* compiled from: ShowkaseComponentsInAGroupScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: v9.o$a$a, reason: collision with other inner class name */
        public static final class C90227a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314824d;

            /* renamed from: e */
            public final /* synthetic */ C33721b0 f314825e;

            /* renamed from: f */
            public final /* synthetic */ ShowkaseBrowserComponent f314826f;

            /* compiled from: ShowkaseComponentsInAGroupScreen.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: v9.o$a$a$a, reason: collision with other inner class name */
            public static final class C90228a extends Lambda implements Function1<ShowkaseBrowserScreenMetadata, ShowkaseBrowserScreenMetadata> {

                /* renamed from: d */
                public final /* synthetic */ ShowkaseBrowserComponent f314827d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90228a(ShowkaseBrowserComponent showkaseBrowserComponent) {
                    super(1);
                    this.f314827d = showkaseBrowserComponent;
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final ShowkaseBrowserScreenMetadata invoke(@NotNull ShowkaseBrowserScreenMetadata update) {
                    Intrinsics.checkNotNullParameter(update, "$this$update");
                    return ShowkaseBrowserScreenMetadata.m235351b(update, null, this.f314827d.getComponentName(), this.f314827d.getStyleName(), this.f314827d.getComponentKey(), false, null, 33, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90227a(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0, ShowkaseBrowserComponent showkaseBrowserComponent) {
                super(0);
                this.f314824d = interfaceC53449i1;
                this.f314825e = c33721b0;
                this.f314826f = showkaseBrowserComponent;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C75082d.m235362d(this.f314824d, new C90228a(this.f314826f));
                C77424h.m242909w(this.f314825e, EnumC75085g.COMPONENT_STYLES);
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: v9.o$a$b */
        public static final class b extends Lambda implements Function1 {

            /* renamed from: d */
            public static final b f314828d = new b();

            public b() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((ShowkaseBrowserComponent) obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(ShowkaseBrowserComponent showkaseBrowserComponent) {
                return null;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: v9.o$a$c */
        public static final class c extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ Function1 f314829d;

            /* renamed from: e */
            public final /* synthetic */ List f314830e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Function1 function1, List list) {
                super(1);
                this.f314829d = function1;
                this.f314830e = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                return this.f314829d.invoke(this.f314830e.get(i14));
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: v9.o$a$d */
        public static final class d extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List f314831d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1 f314832e;

            /* renamed from: f */
            public final /* synthetic */ C33721b0 f314833f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(List list, InterfaceC53449i1 interfaceC53449i1, C33721b0 c33721b0) {
                super(4);
                this.f314831d = list;
                this.f314832e = interfaceC53449i1;
                this.f314833f = c33721b0;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                int i16;
                Intrinsics.checkNotNullParameter(items, "$this$items");
                if ((i15 & 14) == 0) {
                    i16 = (interfaceC3048a.mo12268t(items) ? 4 : 2) | i15;
                } else {
                    i16 = i15;
                }
                if ((i15 & 112) == 0) {
                    i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i16 & 731) == 146 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:144)");
                }
                ShowkaseBrowserComponent showkaseBrowserComponent = (ShowkaseBrowserComponent) this.f314831d.get(i14);
                C77419c.m242872b(showkaseBrowserComponent.getComponentName(), interfaceC3048a, 0);
                C77419c.m242871a(showkaseBrowserComponent, new C90227a(this.f314832e, this.f314833f, showkaseBrowserComponent), interfaceC3048a, 8, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<ShowkaseBrowserComponent> list, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0) {
            super(1);
            this.f314821d = list;
            this.f314822e = interfaceC53449i1;
            this.f314823f = c33721b0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            invoke2(interfaceC2252x);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            List<ShowkaseBrowserComponent> list = this.f314821d;
            InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1 = this.f314822e;
            C33721b0 c33721b0 = this.f314823f;
            LazyColumn.mo7967j(list.size(), null, new c(b.f314828d, list), C76975c.m241306c(-632812321, true, new d(list, interfaceC53449i1, c33721b0)));
        }
    }

    /* compiled from: ShowkaseComponentsInAGroupScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.o$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314834d;

        /* renamed from: e */
        public final /* synthetic */ C33721b0 f314835e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0) {
            super(0);
            this.f314834d = interfaceC53449i1;
            this.f314835e = c33721b0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C77431o.m242974d(this.f314834d, this.f314835e);
        }
    }

    /* compiled from: ShowkaseComponentsInAGroupScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.o$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserComponent>> f314836d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314837e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314838f;

        /* renamed from: g */
        public final /* synthetic */ int f314839g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Map<String, ? extends List<ShowkaseBrowserComponent>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0, int i14) {
            super(2);
            this.f314836d = map;
            this.f314837e = interfaceC53449i1;
            this.f314838f = c33721b0;
            this.f314839g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77431o.m242971a(this.f314836d, this.f314837e, this.f314838f, interfaceC3048a, C53512x1.m167679a(this.f314839g | 1));
        }
    }

    /* compiled from: ShowkaseComponentsInAGroupScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.o$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserComponent>> f314840d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314841e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314842f;

        /* renamed from: g */
        public final /* synthetic */ int f314843g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Map<String, ? extends List<ShowkaseBrowserComponent>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0, int i14) {
            super(2);
            this.f314840d = map;
            this.f314841e = interfaceC53449i1;
            this.f314842f = c33721b0;
            this.f314843g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77431o.m242971a(this.f314840d, this.f314841e, this.f314842f, interfaceC3048a, C53512x1.m167679a(this.f314843g | 1));
        }
    }

    /* renamed from: a */
    public static final void m242971a(@NotNull Map<String, ? extends List<ShowkaseBrowserComponent>> groupedComponentMap, @NotNull InterfaceC53449i1<ShowkaseBrowserScreenMetadata> showkaseBrowserScreenMetadata, @NotNull C33721b0 navController, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(groupedComponentMap, "groupedComponentMap");
        Intrinsics.checkNotNullParameter(showkaseBrowserScreenMetadata, "showkaseBrowserScreenMetadata");
        Intrinsics.checkNotNullParameter(navController, "navController");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1292251161);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1292251161, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseComponentsInAGroupScreen (ShowkaseComponentsInAGroupScreen.kt:16)");
        }
        List<ShowkaseBrowserComponent> list = groupedComponentMap.get(showkaseBrowserScreenMetadata.getValue().getCurrentGroup());
        if (list == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F == null) {
                return;
            }
            interfaceC53450i2Mo12181F.mo12535a(new d(groupedComponentMap, showkaseBrowserScreenMetadata, navController, i14));
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            String componentName = ((ShowkaseBrowserComponent) obj).getComponentName();
            Object arrayList = linkedHashMap.get(componentName);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(componentName, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        Collection<List> collectionValues = linkedHashMap.values();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(collectionValues, 10));
        for (List list2 : collectionValues) {
            Iterator it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((ShowkaseBrowserComponent) next).getIsDefaultStyle()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ShowkaseBrowserComponent showkaseBrowserComponent = (ShowkaseBrowserComponent) next;
            if (showkaseBrowserComponent == null) {
                showkaseBrowserComponent = (ShowkaseBrowserComponent) CollectionsKt.m123361v0(list2);
            }
            arrayList2.add(showkaseBrowserComponent);
        }
        C2080b.m7739a(null, null, null, false, null, null, null, false, new a(m242973c(arrayList2, showkaseBrowserScreenMetadata), showkaseBrowserScreenMetadata, navController), interfaceC3048aMo12172C, 0, SuggestionResultType.REGION);
        C77417a.m242866a(new b(showkaseBrowserScreenMetadata, navController), interfaceC3048aMo12172C, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 == null) {
            return;
        }
        interfaceC53450i2Mo12181F2.mo12535a(new c(groupedComponentMap, showkaseBrowserScreenMetadata, navController, i14));
    }

    /* renamed from: c */
    public static final List<ShowkaseBrowserComponent> m242973c(List<ShowkaseBrowserComponent> list, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1) {
        boolean isSearchActive = interfaceC53449i1.getValue().getIsSearchActive();
        if (isSearchActive) {
            String searchQuery = interfaceC53449i1.getValue().getSearchQuery();
            if (isSearchActive == (!(searchQuery == null || StringsKt.m130339n0(searchQuery)))) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    String searchQuery2 = interfaceC53449i1.getValue().getSearchQuery();
                    Intrinsics.m123812g(searchQuery2);
                    if (C77430n.m242967i(searchQuery2, ((ShowkaseBrowserComponent) obj).getComponentName())) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        }
        return list;
    }

    /* renamed from: d */
    public static final void m242974d(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0) {
        if (interfaceC53449i1.getValue().getIsSearchActive()) {
            C75082d.m235360b(interfaceC53449i1);
        } else {
            C75082d.m235359a(interfaceC53449i1);
            C77424h.m242909w(c33721b0, EnumC75085g.COMPONENT_GROUPS);
        }
    }
}
