package iq2;

import android.content.Context;
import android.location.Location;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.p063eg.shareduicomponents.searchtools.C9454R;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import du3.C23268a;
import hq2.InterfaceC32733l;
import hq2.LodgingLocationState;
import java.util.Iterator;
import java.util.Map;
import jk3.InterfaceC37038a;
import kotlin.AbstractC27767l2;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TypeaheadData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.IdentityInput;
import md0.zl2;
import n10.EgdsSearchFormLocationField;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;
import rp2.C65860b;
import uo2.C76118a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yp2.C85875d;
import yp2.C85878g;

/* compiled from: LodgingLocationScreen.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ae\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001ae\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bH\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001aH\u0010\"\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010!\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\bH\u0082@¢\u0006\u0004\b\"\u0010#\u001aO\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010*\u001aG\u0010-\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010!\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lhq2/h;", "locationState", "Lkotlin/Function1;", "Lhq2/l;", "", "internalAction", "", "dateFormat", "", "useCustomInputTextFeatures", "isPopularDestinationsOn", "isSearchFormCalledFromHome", "isRecentSearchesWithNights", "Lmd0/zl2;", "pageLocation", PhoneLaunchActivity.TAG, "(Lhq2/h;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ZZZZLmd0/zl2;Landroidx/compose/runtime/a;II)V", "Lfp2/l2;", "typeaheadAction", "Lkotlin/Function0;", "userLaunchedPermissionRequestEvent", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "deviceLocationSuggestion", "Ljk3/a;", "locationPermissionState", "isDestination", "isSmallScreen", "n", "(Lfp2/l2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Ljk3/a;ZZ)V", "Lrp2/b;", "locationRequesterHelper", "Landroid/content/Context;", "localContext", "userLaunchedPermissionRequest", "o", "(Lrp2/b;Landroid/content/Context;Lkotlin/jvm/functions/Function1;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmd0/u40;", "contextInput", "currentLocationText", "isLocationPermissionsEnabled", "Lfp2/m2;", "l", "(Lmd0/u40;Lhq2/h;Ljava/lang/String;Ljava/lang/String;ZZZZ)Lfp2/m2;", "Landroid/location/Location;", "location", "m", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Landroid/location/Location;ZZ)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iq2.u */
/* loaded from: classes2.dex */
public final class C35386u {

    /* compiled from: LodgingLocationScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.LodgingLocationScreenKt$LodgingLocationScreen$1$1", m123675f = "LodgingLocationScreen.kt", m123676l = {68}, m123677m = "invokeSuspend")
    /* renamed from: iq2.u$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f135174d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC37038a f135175e;

        /* renamed from: f */
        public final /* synthetic */ LodgingLocationState f135176f;

        /* renamed from: g */
        public final /* synthetic */ C65860b f135177g;

        /* renamed from: h */
        public final /* synthetic */ Context f135178h;

        /* renamed from: i */
        public final /* synthetic */ Function1<InterfaceC32733l, Unit> f135179i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC37038a interfaceC37038a, LodgingLocationState lodgingLocationState, C65860b c65860b, Context context, Function1<? super InterfaceC32733l, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f135175e = interfaceC37038a;
            this.f135176f = lodgingLocationState;
            this.f135177g = c65860b;
            this.f135178h = context;
            this.f135179i = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f135175e, this.f135176f, this.f135177g, this.f135178h, this.f135179i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f135174d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (C85875d.m269610d(this.f135175e) && this.f135176f.getDeviceLocationSuggestion() == null) {
                    C65860b c65860b = this.f135177g;
                    Context context = this.f135178h;
                    Function1<InterfaceC32733l, Unit> function1 = this.f135179i;
                    this.f135174d = 1;
                    if (C35386u.m105738p(c65860b, context, function1, false, false, this, 24, null) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingLocationScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.LodgingLocationScreenKt$LodgingLocationScreen$locationPermissionState$1$1$2", m123675f = "LodgingLocationScreen.kt", m123676l = {59}, m123677m = "invokeSuspend")
    /* renamed from: iq2.u$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f135180d;

        /* renamed from: e */
        public final /* synthetic */ C65860b f135181e;

        /* renamed from: f */
        public final /* synthetic */ Context f135182f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InterfaceC32733l, Unit> f135183g;

        /* renamed from: h */
        public final /* synthetic */ boolean f135184h;

        /* renamed from: i */
        public final /* synthetic */ boolean f135185i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(C65860b c65860b, Context context, Function1<? super InterfaceC32733l, Unit> function1, boolean z14, boolean z15, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f135181e = c65860b;
            this.f135182f = context;
            this.f135183g = function1;
            this.f135184h = z14;
            this.f135185i = z15;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f135181e, this.f135182f, this.f135183g, this.f135184h, this.f135185i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f135180d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C65860b c65860b = this.f135181e;
                Context context = this.f135182f;
                Function1<InterfaceC32733l, Unit> function1 = this.f135183g;
                boolean z14 = this.f135184h;
                boolean z15 = this.f135185i;
                this.f135180d = 1;
                if (C35386u.m105737o(c65860b, context, function1, z14, z15, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0122  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m105728f(@org.jetbrains.annotations.NotNull final hq2.LodgingLocationState r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super hq2.InterfaceC32733l, kotlin.Unit> r24, @org.jetbrains.annotations.NotNull final java.lang.String r25, boolean r26, boolean r27, boolean r28, boolean r29, md0.zl2 r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: iq2.C35386u.m105728f(hq2.h, kotlin.jvm.functions.Function1, java.lang.String, boolean, boolean, boolean, boolean, md0.zl2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m105729g(InterfaceC53449i1 interfaceC53449i1, InterfaceC84103o0 interfaceC84103o0, C65860b c65860b, Context context, Function1 function1, boolean z14, Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zBooleanValue = ((Boolean) interfaceC53449i1.getValue()).booleanValue();
        if (!it.isEmpty()) {
            Iterator it4 = it.entrySet().iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                if (((Boolean) ((Map.Entry) it4.next()).getValue()).booleanValue()) {
                    C84086k.m264625d(interfaceC84103o0, null, null, new b(c65860b, context, function1, zBooleanValue, z14, null), 3, null);
                    break;
                }
            }
        }
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m105730h(Function1 function1, LodgingLocationState lodgingLocationState, InterfaceC37038a interfaceC37038a, boolean z14, boolean z15, final InterfaceC53449i1 interfaceC53449i1, AbstractC27767l2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m105736n(it, function1, new Function0() { // from class: iq2.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C35386u.m105731i(interfaceC53449i1);
            }
        }, lodgingLocationState.getDeviceLocationSuggestion(), interfaceC37038a, z14, z15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m105731i(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m105732j(LodgingLocationState lodgingLocationState, Function1 function1, String str, boolean z14, boolean z15, boolean z16, boolean z17, zl2 zl2Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m105728f(lodgingLocationState, function1, str, z14, z15, z16, z17, zl2Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final TypeaheadData m105734l(ContextInput contextInput, LodgingLocationState lodgingLocationState, String str, String str2, boolean z14, boolean z15, boolean z16, boolean z17) {
        String type;
        RegionNames regionNames;
        AbstractC46506w0<String> abstractC46506w0M148364c;
        EgdsSearchFormLocationField locationField = lodgingLocationState.getLocationField();
        SuggestionV4 suggestion = lodgingLocationState.getSuggestion();
        IdentityInput identityInputM146515a = contextInput.m158964h().m146515a();
        String primaryDisplayName = null;
        String strM146515a = (identityInputM146515a == null || (abstractC46506w0M148364c = identityInputM146515a.m148364c()) == null) ? null : abstractC46506w0M148364c.m146515a();
        if (strM146515a == null) {
            strM146515a = "";
        }
        String duaid = identityInputM146515a != null ? identityInputM146515a.getDuaid() : null;
        if (duaid == null) {
            duaid = "";
        }
        String str3 = strM146515a;
        int siteId = contextInput.getSiteId();
        String locale = contextInput.getLocale();
        String label = locationField != null ? locationField.getLabel() : null;
        if (label == null) {
            label = "";
        }
        TypeaheadInfoFragment typeaheadInfoFragmentM269626i = locationField != null ? C85878g.m269626i(locationField) : null;
        if (suggestion != null && (regionNames = suggestion.getRegionNames()) != null) {
            primaryDisplayName = regionNames.getPrimaryDisplayName();
        }
        return new TypeaheadData(str3, duaid, siteId, locale, label, primaryDisplayName != null ? primaryDisplayName : "", null, null, null, typeaheadInfoFragmentM269626i, null, locationField, false, str, (lodgingLocationState.getDeviceLocationSuggestion() == null && z14) ? false : true, false, null, null, null, null, false, (suggestion == null || (type = suggestion.getType()) == null) ? false : type.equals(Constants.SEARCH_TYPE_CURRENT_LOCATION), str2, null, null, false, z16, z15, z17, null, 597661120, null);
    }

    /* renamed from: m */
    public static final void m105735m(Context context, Function1<? super InterfaceC32733l, Unit> function1, Location location, boolean z14, boolean z15) {
        String string = context.getString(C9454R.string.typeahead_current_location);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SuggestionV4 suggestionV4M269607a = C85875d.m269607a(string, location);
        boolean zM238296i = C76118a.m238296i(context);
        function1.invoke(new InterfaceC32733l.o(suggestionV4M269607a));
        if (z14) {
            if (z15) {
                function1.invoke(new InterfaceC32733l.m(suggestionV4M269607a, zM238296i));
            } else {
                function1.invoke(new InterfaceC32733l.x(suggestionV4M269607a, zM238296i));
            }
        }
    }

    /* renamed from: n */
    public static final void m105736n(@NotNull AbstractC27767l2 typeaheadAction, @NotNull Function1<? super InterfaceC32733l, Unit> internalAction, @NotNull Function0<Unit> userLaunchedPermissionRequestEvent, SuggestionV4 suggestionV4, InterfaceC37038a interfaceC37038a, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(typeaheadAction, "typeaheadAction");
        Intrinsics.checkNotNullParameter(internalAction, "internalAction");
        Intrinsics.checkNotNullParameter(userLaunchedPermissionRequestEvent, "userLaunchedPermissionRequestEvent");
        if (typeaheadAction instanceof AbstractC27767l2.d) {
            internalAction.invoke(InterfaceC32733l.v.f123148a);
            return;
        }
        boolean z16 = typeaheadAction instanceof AbstractC27767l2.c;
        if (z16 && suggestionV4 == null) {
            userLaunchedPermissionRequestEvent.invoke();
            if (interfaceC37038a != null) {
                interfaceC37038a.mo110653a();
                return;
            }
            return;
        }
        boolean z17 = typeaheadAction instanceof AbstractC27767l2.a;
        if (z17 && z14) {
            internalAction.invoke(new InterfaceC32733l.m(((AbstractC27767l2.a) typeaheadAction).getSelectedSuggestions(), z15));
            return;
        }
        if (z17 && !z14) {
            internalAction.invoke(new InterfaceC32733l.x(((AbstractC27767l2.a) typeaheadAction).getSelectedSuggestions(), z15));
            return;
        }
        if (z16 && z14) {
            internalAction.invoke(new InterfaceC32733l.m(suggestionV4, z15));
        } else {
            if (!z16 || z14) {
                return;
            }
            internalAction.invoke(new InterfaceC32733l.x(suggestionV4, z15));
        }
    }

    /* renamed from: o */
    public static final Object m105737o(C65860b c65860b, final Context context, final Function1<? super InterfaceC32733l, Unit> function1, final boolean z14, final boolean z15, Continuation<? super Unit> continuation) {
        Object objM206734d = C65860b.m206734d(c65860b, context, new Function1() { // from class: iq2.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C35386u.m105739q(context, function1, z14, z15, (Location) obj);
            }
        }, null, continuation, 4, null);
        return objM206734d == C23268a.m68194g() ? objM206734d : Unit.f159932a;
    }

    /* renamed from: p */
    public static /* synthetic */ Object m105738p(C65860b c65860b, Context context, Function1 function1, boolean z14, boolean z15, Continuation continuation, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        boolean z16 = z14;
        if ((i14 & 16) != 0) {
            z15 = true;
        }
        return m105737o(c65860b, context, function1, z16, z15, continuation);
    }

    /* renamed from: q */
    public static final Unit m105739q(Context context, Function1 function1, boolean z14, boolean z15, Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        m105735m(context, function1, location, z14, z15);
        return Unit.f159932a;
    }
}
