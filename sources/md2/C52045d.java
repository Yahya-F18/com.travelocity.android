package md2;

import a03.InterfaceC0087n;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.ExploreDestinationCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p254fz.PropertyExploreDestinationQuery;
import p325iv.PropertySearchQuery;
import p497oy.PropertySearchListingPlaceholder;
import p662v4.C77246a;
import rz2.C66892f0;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: DestinationPrefetch.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00002\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0000¢\u0006\u0004\b\u0011\u0010\u0005¨\u0006\u0012"}, m122960d2 = {"", "Liv/b$f0;", "exploreCardList", "Loy/hd$a;", PhoneLaunchActivity.TAG, "(Ljava/util/List;)Ljava/util/List;", "Lmd0/u40;", "contextInput", "Lmd2/b;", "viewModel", "", "b", "(Lmd0/u40;Lmd2/b;Landroidx/compose/runtime/a;I)V", "metadatums", "", "d", "(Ljava/util/List;)Ljava/lang/String;", "e", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: md2.d */
/* loaded from: classes19.dex */
public final class C52045d {

    /* compiled from: DestinationPrefetch.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.destinationExplore.DestinationPrefetchKt$PreLoadExploreCard$1$1$1", m123675f = "DestinationPrefetch.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: md2.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f208024d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PropertyExploreDestinationQuery.Data> f208025e;

        /* renamed from: f */
        public final /* synthetic */ PropertyExploreDestinationQuery f208026f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<PropertyExploreDestinationQuery.Data> interfaceC0087n, PropertyExploreDestinationQuery propertyExploreDestinationQuery, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f208025e = interfaceC0087n;
            this.f208026f = propertyExploreDestinationQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f208025e, this.f208026f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f208024d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(this.f208025e, this.f208026f, null, null, false, 14, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: b */
    public static final void m163737b(@NotNull final ContextInput contextInput, @NotNull final C52041b viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(891330683);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(contextInput) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(891330683, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.destinationExplore.PreLoadExploreCard (DestinationPrefetch.kt:29)");
            }
            List<PropertySearchListingPlaceholder.PlaceholderMetadatum> listM163727p3 = viewModel.m163727p3();
            if (listM163727p3 != null) {
                PropertyExploreDestinationQuery.ExploreDestination exploreDestination = (PropertyExploreDestinationQuery.ExploreDestination) C77246a.m242495c(viewModel.m163728q3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
                interfaceC3048aMo12172C.mo12271u(-1636540763);
                if (exploreDestination == null) {
                    String strM163739d = m163739d(listM163727p3);
                    List<String> listM163740e = m163740e(listM163727p3);
                    if (strM163739d != null && listM163740e != null) {
                        PropertyExploreDestinationQuery propertyExploreDestinationQuery = new PropertyExploreDestinationQuery(contextInput, new ExploreDestinationCriteriaInput(strM163739d, AbstractC46506w0.INSTANCE.m146519c(listM163740e)));
                        InterfaceC0087n interfaceC0087nM209699x = C66892f0.m209699x(propertyExploreDestinationQuery, null, false, false, interfaceC3048aMo12172C, 0, 14);
                        interfaceC3048aMo12172C.mo12271u(1377437012);
                        boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC0087nM209699x) | interfaceC3048aMo12172C.mo12203Q(propertyExploreDestinationQuery);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new a(interfaceC0087nM209699x, propertyExploreDestinationQuery, null);
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C90423g0.m167427g(propertyExploreDestinationQuery, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
                        InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(interfaceC0087nM209699x.getState(), null, null, null, interfaceC3048aMo12172C, 0, 7);
                        if (interfaceC53426d3M242495c.getValue() instanceof AbstractC76863d.Success) {
                            PropertyExploreDestinationQuery.Data data = (PropertyExploreDestinationQuery.Data) ((AbstractC76863d) interfaceC53426d3M242495c.getValue()).mo240752a();
                            viewModel.m163729r3(data != null ? data.getExploreDestination() : null);
                        }
                    }
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: md2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52045d.m163738c(contextInput, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m163738c(ContextInput contextInput, C52041b c52041b, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m163737b(contextInput, c52041b, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final String m163739d(List<PropertySearchListingPlaceholder.PlaceholderMetadatum> list) {
        Object next;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((PropertySearchListingPlaceholder.PlaceholderMetadatum) next).getKey(), "destinationId")) {
                    break;
                }
            }
            PropertySearchListingPlaceholder.PlaceholderMetadatum placeholderMetadatum = (PropertySearchListingPlaceholder.PlaceholderMetadatum) next;
            if (placeholderMetadatum != null) {
                return placeholderMetadatum.getValue();
            }
        }
        return null;
    }

    /* renamed from: e */
    public static final List<String> m163740e(List<PropertySearchListingPlaceholder.PlaceholderMetadatum> list) {
        Object next;
        String value;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((PropertySearchListingPlaceholder.PlaceholderMetadatum) next).getKey(), "exploreIds")) {
                    break;
                }
            }
            PropertySearchListingPlaceholder.PlaceholderMetadatum placeholderMetadatum = (PropertySearchListingPlaceholder.PlaceholderMetadatum) next;
            if (placeholderMetadatum != null && (value = placeholderMetadatum.getValue()) != null) {
                return StringsKt.split$default(value, new String[]{","}, false, 0, 6, null);
            }
        }
        return null;
    }

    /* renamed from: f */
    public static final List<PropertySearchListingPlaceholder.PlaceholderMetadatum> m163741f(@NotNull List<PropertySearchQuery.PropertySearchListing> exploreCardList) {
        List<PropertySearchListingPlaceholder.PlaceholderMetadatum> listM183451b;
        PropertySearchListingPlaceholder propertySearchListingPlaceholder;
        Intrinsics.checkNotNullParameter(exploreCardList, "exploreCardList");
        Iterator<T> it = exploreCardList.iterator();
        do {
            listM183451b = null;
            if (!it.hasNext()) {
                break;
            }
            PropertySearchQuery.OnPropertySearchListingPlaceholder onPropertySearchListingPlaceholder = ((PropertySearchQuery.PropertySearchListing) it.next()).getOnPropertySearchListingPlaceholder();
            if (onPropertySearchListingPlaceholder != null && (propertySearchListingPlaceholder = onPropertySearchListingPlaceholder.getPropertySearchListingPlaceholder()) != null) {
                listM183451b = propertySearchListingPlaceholder.m183451b();
            }
        } while (listM183451b == null);
        return listM183451b;
    }
}
