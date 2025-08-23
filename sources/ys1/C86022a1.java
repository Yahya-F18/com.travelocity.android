package ys1;

import ad3.EGDSRadioButtonAttributes;
import android.annotation.SuppressLint;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18443m0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import ge.EgdsBasicRadioGroups;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.UiBanner;
import kotlin.C33747p;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.SocialConnectionsClientContextInput;
import md0.SocialConnectionsProfileSettingsSectionInput;
import md0.SocialConnectionsSaveProfileSettingsRequestInput;
import md0.xx1;
import md0.zl2;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p572rd.PublicProfileSettingsQuery;
import p572rd.SavePublicProfileSettingsMutation;
import p658v0.C76975c;
import rz2.C66892f0;
import rz2.C66903q;
import sb3.EnumC68193r;
import td.ProfileSettingsFailureFragment;
import td.SocialConnectionButtonFragment;
import td.SocialConnectionsBasicRadioGroupFragment;
import td.SocialConnectionsProfileSettingsSuccessFragment;
import tz2.C74592x;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import ws1.C80829i;
import ws2.C80830a;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xs1.C83916h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import ys1.AbstractC86032e;
import ys1.C86053l;

/* compiled from: PublicProfileSettings.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0006\u001a3\u0010\t\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\u000e\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a-\u0010\u0019\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a#\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001b2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020 2\u0006\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\"\u0010#\u001a\u001f\u0010$\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\b$\u0010%\u001a\r\u0010'\u001a\u00020&¢\u0006\u0004\b'\u0010(\"\u0017\u0010.\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\")\u00105\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0016000/8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00066"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lrd/a$b;", "state", "Lys1/l;", "connectionViewModel", "Li7/p;", "navController", "", "p", "(Ln0/d3;Lys1/l;Li7/p;Landroidx/compose/runtime/a;I)V", "Ltd/q1;", "data", "viewModel", "q", "(Ltd/q1;Lys1/l;Li7/p;Landroidx/compose/runtime/a;II)V", "Ltd/q1$b;", "profileSettingOption", "k", "(Ltd/q1$b;Landroidx/compose/runtime/a;I)V", "Lge/l0;", UrlParamsAndKeys.optionsParam, "", "groupName", "selectedValue", "m", "(Lge/l0;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "Lge/l0$a;", "Lad3/a;", "z", "(Ljava/util/List;)Ljava/util/List;", "Landroidx/compose/material/h3;", "snackBarHostState", "x", "(Landroidx/compose/material/h3;Lys1/l;Landroidx/compose/runtime/a;I)V", "C", "(Ljava/lang/String;Ljava/lang/String;)V", "Lmd0/qj3;", "A", "()Lmd0/qj3;", "Lmd0/zh3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/zh3;", "B", "()Lmd0/zh3;", "clientContext", "", "", "b", "Ljava/util/Map;", "getRadioGroupSelections", "()Ljava/util/Map;", "radioGroupSelections", "connections_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ys1.a1 */
/* loaded from: classes18.dex */
public final class C86022a1 {

    /* renamed from: a */
    @NotNull
    public static final SocialConnectionsClientContextInput f354854a = new SocialConnectionsClientContextInput(xx1.f206408l, AbstractC46506w0.INSTANCE.m146518b(MJExtensionShareKt.SHARE_PAGE_ID), zl2.f207715k);

    /* renamed from: b */
    @NotNull
    public static final Map<String, List<String>> f354855b = new LinkedHashMap();

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: ys1.a1$a */
    public static final class a extends Lambda implements Function1 {

        /* renamed from: d */
        public static final a f354856d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((SocialConnectionsProfileSettingsSuccessFragment.Section) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(SocialConnectionsProfileSettingsSuccessFragment.Section section) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: ys1.a1$b */
    public static final class b extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f354857d;

        /* renamed from: e */
        public final /* synthetic */ List f354858e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function1 function1, List list) {
            super(1);
            this.f354857d = function1;
            this.f354858e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f354857d.invoke(this.f354858e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: ys1.a1$c */
    public static final class c extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f354859d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List list) {
            super(4);
            this.f354859d = list;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
            }
            SocialConnectionsProfileSettingsSuccessFragment.Section section = (SocialConnectionsProfileSettingsSuccessFragment.Section) this.f354859d.get(i14);
            interfaceC3048a.mo12271u(885709389);
            C86022a1.m270151k(section, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: PublicProfileSettings.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.connections.socialconnections.PublicProfileSettingsKt$SaveSettingsToastMessage$1$1", m123675f = "PublicProfileSettings.kt", m123676l = {249}, m123677m = "invokeSuspend")
    /* renamed from: ys1.a1$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f354860d;

        /* renamed from: e */
        public final /* synthetic */ C86053l f354861e;

        /* renamed from: f */
        public final /* synthetic */ C2749h3 f354862f;

        /* compiled from: PublicProfileSettings.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ys1.a1$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C2749h3 f354863d;

            public a(C2749h3 c2749h3) {
                this.f354863d = c2749h3;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C86053l.ConnectionHubMutationState connectionHubMutationState, Continuation<? super Unit> continuation) {
                SavePublicProfileSettingsMutation.SavePublicProfileSettings savePublicProfileSettings;
                SavePublicProfileSettingsMutation.OnSocialConnectionsSaveProfileSettingsSuccessResponse onSocialConnectionsSaveProfileSettingsSuccessResponse;
                SavePublicProfileSettingsMutation.Action action;
                SavePublicProfileSettingsMutation.Toast toast;
                String text;
                Object objM10859e;
                SavePublicProfileSettingsMutation.Data dataMo240752a = connectionHubMutationState.m270218a().mo240752a();
                return (dataMo240752a == null || (savePublicProfileSettings = dataMo240752a.getSavePublicProfileSettings()) == null || (onSocialConnectionsSaveProfileSettingsSuccessResponse = savePublicProfileSettings.getOnSocialConnectionsSaveProfileSettingsSuccessResponse()) == null || (action = onSocialConnectionsSaveProfileSettingsSuccessResponse.getAction()) == null || (toast = action.getToast()) == null || (text = toast.getText()) == null || (objM10859e = C2749h3.m10859e(this.f354863d, text, null, null, continuation, 6, null)) != C23268a.m68194g()) ? Unit.f159932a : objM10859e;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C86053l c86053l, C2749h3 c2749h3, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f354861e = c86053l;
            this.f354862f = c2749h3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f354861e, this.f354862f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f354860d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<C86053l.ConnectionHubMutationState> interfaceC5625s0M270216p3 = this.f354861e.m270216p3();
                a aVar = new a(this.f354862f);
                this.f354860d = 1;
                if (interfaceC5625s0M270216p3.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    /* renamed from: A */
    public static final SocialConnectionsSaveProfileSettingsRequestInput m270138A() {
        Map<String, List<String>> map = f354855b;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            arrayList.add(new SocialConnectionsProfileSettingsSectionInput(entry.getKey(), CollectionsKt.m123352q1(entry.getValue())));
        }
        return new SocialConnectionsSaveProfileSettingsRequestInput(arrayList);
    }

    @NotNull
    /* renamed from: B */
    public static final SocialConnectionsClientContextInput m270139B() {
        return f354854a;
    }

    /* renamed from: C */
    public static final void m270140C(String str, @NotNull String selectedValue) {
        Intrinsics.checkNotNullParameter(selectedValue, "selectedValue");
        if (str != null) {
            Map<String, List<String>> map = f354855b;
            List<String> arrayList = map.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                map.put(str, arrayList);
            }
            List<String> list = arrayList;
            list.clear();
            list.add(selectedValue);
        }
    }

    /* renamed from: k */
    public static final void m270151k(@NotNull final SocialConnectionsProfileSettingsSuccessFragment.Section profileSettingOption, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        SocialConnectionsBasicRadioGroupFragment.BasicRadioGroup basicRadioGroup;
        SocialConnectionsBasicRadioGroupFragment.BasicRadioGroup basicRadioGroup2;
        EgdsBasicRadioGroups egdsBasicRadioGroups;
        SocialConnectionsBasicRadioGroupFragment.BasicRadioGroup basicRadioGroup3;
        EgdsBasicRadioGroups egdsBasicRadioGroups2;
        SocialConnectionsBasicRadioGroupFragment.BasicRadioGroup basicRadioGroup4;
        EgdsBasicRadioGroups egdsBasicRadioGroups3;
        Intrinsics.checkNotNullParameter(profileSettingOption, "profileSettingOption");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1619219312);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(profileSettingOption) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1619219312, i15, -1, "com.eg.shareduicomponents.connections.socialconnections.ProfileSetting (PublicProfileSettings.kt:168)");
            }
            SocialConnectionsBasicRadioGroupFragment socialConnectionsBasicRadioGroupFragment = profileSettingOption.getSocialConnectionsBasicRadioGroupFragment();
            EgdsBasicRadioGroups egdsBasicRadioGroups4 = null;
            String groupName = (socialConnectionsBasicRadioGroupFragment == null || (basicRadioGroup4 = socialConnectionsBasicRadioGroupFragment.getBasicRadioGroup()) == null || (egdsBasicRadioGroups3 = basicRadioGroup4.getEgdsBasicRadioGroups()) == null) ? null : egdsBasicRadioGroups3.getGroupName();
            SocialConnectionsBasicRadioGroupFragment socialConnectionsBasicRadioGroupFragment2 = profileSettingOption.getSocialConnectionsBasicRadioGroupFragment();
            String selected = (socialConnectionsBasicRadioGroupFragment2 == null || (basicRadioGroup3 = socialConnectionsBasicRadioGroupFragment2.getBasicRadioGroup()) == null || (egdsBasicRadioGroups2 = basicRadioGroup3.getEgdsBasicRadioGroups()) == null) ? null : egdsBasicRadioGroups2.getSelected();
            SocialConnectionsBasicRadioGroupFragment socialConnectionsBasicRadioGroupFragment3 = profileSettingOption.getSocialConnectionsBasicRadioGroupFragment();
            String label = (socialConnectionsBasicRadioGroupFragment3 == null || (basicRadioGroup2 = socialConnectionsBasicRadioGroupFragment3.getBasicRadioGroup()) == null || (egdsBasicRadioGroups = basicRadioGroup2.getEgdsBasicRadioGroups()) == null) ? null : egdsBasicRadioGroups.getLabel();
            interfaceC3048aMo12172C.mo12271u(-1865710823);
            if (label != null) {
                C18465v0.m46468a(label, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "publicProfileHeadingTestTag"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "public_profile_settings_spacer_1"), interfaceC3048aMo12172C, 0);
            SocialConnectionsBasicRadioGroupFragment socialConnectionsBasicRadioGroupFragment4 = profileSettingOption.getSocialConnectionsBasicRadioGroupFragment();
            if (socialConnectionsBasicRadioGroupFragment4 != null && (basicRadioGroup = socialConnectionsBasicRadioGroupFragment4.getBasicRadioGroup()) != null) {
                egdsBasicRadioGroups4 = basicRadioGroup.getEgdsBasicRadioGroups();
            }
            m270153m(egdsBasicRadioGroups4, groupName, selected, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ys1.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86022a1.m270152l(profileSettingOption, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m270152l(SocialConnectionsProfileSettingsSuccessFragment.Section section, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270151k(section, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m270153m(final EgdsBasicRadioGroups egdsBasicRadioGroups, final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Integer numValueOf;
        List<EgdsBasicRadioGroups.Option> listM87836d;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1394004497);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsBasicRadioGroups) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1394004497, i15, -1, "com.eg.shareduicomponents.connections.socialconnections.ProfileSettingOptions (PublicProfileSettings.kt:201)");
            }
            if (egdsBasicRadioGroups == null || (listM87836d = egdsBasicRadioGroups.m87836d()) == null) {
                numValueOf = null;
            } else {
                Iterator<EgdsBasicRadioGroups.Option> it = listM87836d.iterator();
                int i16 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i16 = -1;
                        break;
                    } else if (Intrinsics.m123810e(it.next().getValue(), str2)) {
                        break;
                    } else {
                        i16++;
                    }
                }
                numValueOf = Integer.valueOf(i16);
            }
            interfaceC3048aMo12172C.mo12271u(1840275657);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = numValueOf != null ? C53513x2.m167685f(Integer.valueOf(numValueOf.intValue()), null, 2, null) : null;
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1840275717);
            if (interfaceC53449i1 == null) {
                interfaceC3048aMo12172C.mo12271u(1840277608);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = C53513x2.m167685f(-1, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
            }
            InterfaceC53449i1 interfaceC53449i12 = interfaceC53449i1;
            interfaceC3048aMo12172C.mo12262r();
            List<EGDSRadioButtonAttributes> listM270166z = m270166z(egdsBasicRadioGroups != null ? egdsBasicRadioGroups.m87836d() : null);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null), "publicProfileOptionTestTag");
            interfaceC3048aMo12172C.mo12271u(1840283909);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsBasicRadioGroups) | ((i15 & 112) == 32);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: ys1.y0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C86022a1.m270154n(egdsBasicRadioGroups, str, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18443m0.m46090d(listM270166z, modifierM15206a, (Function1) objMo12199O3, null, interfaceC53449i12, interfaceC3048aMo12172C, 48, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ys1.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86022a1.m270155o(egdsBasicRadioGroups, str, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m270154n(EgdsBasicRadioGroups egdsBasicRadioGroups, String str, int i14) {
        List<EgdsBasicRadioGroups.Option> listM87836d;
        EgdsBasicRadioGroups.Option option;
        if (egdsBasicRadioGroups != null && (listM87836d = egdsBasicRadioGroups.m87836d()) != null && (option = listM87836d.get(i14)) != null) {
            m270140C(str, option.getValue());
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m270155o(EgdsBasicRadioGroups egdsBasicRadioGroups, String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270153m(egdsBasicRadioGroups, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m270156p(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<PublicProfileSettingsQuery.Data>> state, @NotNull final C86053l connectionViewModel, @NotNull final C33747p navController, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ProfileSettingsFailureFragment.Error error;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(connectionViewModel, "connectionViewModel");
        Intrinsics.checkNotNullParameter(navController, "navController");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(454682452);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(connectionViewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navController) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(454682452, i15, -1, "com.eg.shareduicomponents.connections.socialconnections.PublicProfileSettings (PublicProfileSettings.kt:67)");
            }
            AbstractC76863d<PublicProfileSettingsQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(1777191238);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(1777311301);
                AbstractC76863d.Success success = (AbstractC76863d.Success) value;
                if (((PublicProfileSettingsQuery.Data) success.mo240752a()).getSocialConnections().getProfileSettings().getProfileSettingsFailureFragment() != null) {
                    interfaceC3048aMo12172C.mo12271u(-1605232106);
                    ProfileSettingsFailureFragment profileSettingsFailureFragment = ((PublicProfileSettingsQuery.Data) success.mo240752a()).getSocialConnections().getProfileSettings().getProfileSettingsFailureFragment();
                    UiBanner uiBanner = (profileSettingsFailureFragment == null || (error = profileSettingsFailureFragment.getError()) == null) ? null : error.getUiBanner();
                    if (uiBanner != null) {
                        String heading = uiBanner.getHeading();
                        if (heading == null) {
                            heading = "";
                        }
                        C80829i.m255745o(heading, uiBanner.getMessage(), null, null, interfaceC3048aMo12172C, 0, 12);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                } else if (((PublicProfileSettingsQuery.Data) success.mo240752a()).getSocialConnections().getProfileSettings().getSocialConnectionsProfileSettingsSuccessFragment() != null) {
                    interfaceC3048aMo12172C.mo12271u(1777951544);
                    m270157q(((PublicProfileSettingsQuery.Data) success.mo240752a()).getSocialConnections().getProfileSettings().getSocialConnectionsProfileSettingsSuccessFragment(), connectionViewModel, navController, interfaceC3048aMo12172C, i15 & 1008, 0);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1778340222);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1778371005);
                C80829i.m255745o(null, null, null, null, interfaceC3048aMo12172C, 0, 15);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ys1.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86022a1.m270163w(state, connectionViewModel, navController, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final void m270157q(SocialConnectionsProfileSettingsSuccessFragment socialConnectionsProfileSettingsSuccessFragment, @NotNull C86053l c86053l, @NotNull final C33747p navController, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        SocialConnectionsProfileSettingsSuccessFragment socialConnectionsProfileSettingsSuccessFragment2;
        int i16;
        final SocialConnectionsProfileSettingsSuccessFragment socialConnectionsProfileSettingsSuccessFragment3;
        SocialConnectionsProfileSettingsSuccessFragment.SaveButton saveButton;
        SocialConnectionButtonFragment socialConnectionButtonFragment;
        SocialConnectionButtonFragment.Button button;
        final C86053l viewModel = c86053l;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(navController, "navController");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-273496526);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            socialConnectionsProfileSettingsSuccessFragment2 = socialConnectionsProfileSettingsSuccessFragment;
        } else if ((i14 & 6) == 0) {
            socialConnectionsProfileSettingsSuccessFragment2 = socialConnectionsProfileSettingsSuccessFragment;
            i16 = (interfaceC3048aMo12172C.mo12203Q(socialConnectionsProfileSettingsSuccessFragment2) ? 4 : 2) | i14;
        } else {
            socialConnectionsProfileSettingsSuccessFragment2 = socialConnectionsProfileSettingsSuccessFragment;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(navController) ? 256 : 128;
        }
        int i18 = i16;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            socialConnectionsProfileSettingsSuccessFragment3 = socialConnectionsProfileSettingsSuccessFragment2;
        } else {
            SocialConnectionsProfileSettingsSuccessFragment socialConnectionsProfileSettingsSuccessFragment4 = i17 != 0 ? null : socialConnectionsProfileSettingsSuccessFragment2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-273496526, i18, -1, "com.eg.shareduicomponents.connections.socialconnections.PublicProfileSettings (PublicProfileSettings.kt:110)");
            }
            final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            final InterfaceC74591w interfaceC74591w = (InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            String navigationTitle = socialConnectionsProfileSettingsSuccessFragment4 != null ? socialConnectionsProfileSettingsSuccessFragment4.getNavigationTitle() : null;
            String primary = (socialConnectionsProfileSettingsSuccessFragment4 == null || (saveButton = socialConnectionsProfileSettingsSuccessFragment4.getSaveButton()) == null || (socialConnectionButtonFragment = saveButton.getSocialConnectionButtonFragment()) == null || (button = socialConnectionButtonFragment.getButton()) == null) ? null : button.getPrimary();
            List<SocialConnectionsProfileSettingsSuccessFragment.Section> listM225254c = socialConnectionsProfileSettingsSuccessFragment4 != null ? socialConnectionsProfileSettingsSuccessFragment4.m225254c() : null;
            LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
            C80830a.m255775x(C74592x.m234673a(interfaceC74591w), null, 1, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6778d(C2043r1.m7571f(companion, 0.0f, 1, null), C18516a.f60310a.m47731lp(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), "public_profile_settings_column");
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            SocialConnectionsProfileSettingsSuccessFragment socialConnectionsProfileSettingsSuccessFragment5 = socialConnectionsProfileSettingsSuccessFragment4;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(1192654627);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(navController);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ys1.r0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C86022a1.m270160t(navController);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            final List<SocialConnectionsProfileSettingsSuccessFragment.Section> list = listM225254c;
            C86040g1.m270186i(null, navigationTitle, (Function0) objMo12199O, null, null, interfaceC3048aMo12172C, 0, 25);
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i19), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
            Modifier modifierM7350m = C1998d1.m7350m(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i19), 0.0f, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12271u(966065325);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(navController);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ys1.s0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C86022a1.m270161u(navController);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C83916h.m264155e(lazyListStateM7737c, false, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 2);
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7350m(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i19), 0.0f, 2, null), "public_profile_settings_lazy_column");
            interfaceC3048aMo12172C.mo12271u(1192671221);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(list);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: ys1.t0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C86022a1.m270158r(list, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7739a(modifierM15206a2, null, null, false, null, null, null, false, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0, 254);
            AbstractC82441k.Primary primary2 = new AbstractC82441k.Primary(EnumC82438h.f340254h);
            Modifier modifierM15206a3 = C3519q2.m15206a(C1998d1.m7348k(C2043r1.m7573h(companion, 0.0f, 1, null), c18518c.m48144E5(interfaceC3048aMo12172C, i19)), "public_profile_settings_egdsbutton");
            interfaceC3048aMo12172C.mo12271u(1192681793);
            viewModel = c86053l;
            boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(interfaceC74591w) | interfaceC3048aMo12172C.mo12203Q(viewModel) | interfaceC3048aMo12172C.mo12203Q(contextInputM209675E);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function0() { // from class: ys1.u0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C86022a1.m270159s(interfaceC74591w, viewModel, contextInputM209675E);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(primary2, (Function0) objMo12199O4, modifierM15206a3, null, primary, null, false, false, false, null, interfaceC3048aMo12172C, 6, 1000);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            m270164x(new C2749h3(), viewModel, interfaceC3048aMo12172C, i18 & 112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            socialConnectionsProfileSettingsSuccessFragment3 = socialConnectionsProfileSettingsSuccessFragment5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ys1.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86022a1.m270162v(socialConnectionsProfileSettingsSuccessFragment3, viewModel, navController, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m270158r(List list, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (list != null) {
            LazyColumn.mo7967j(list.size(), null, new b(a.f354856d, list), C76975c.m241306c(-632812321, true, new c(list)));
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m270159s(InterfaceC74591w interfaceC74591w, C86053l c86053l, ContextInput contextInput) {
        C80830a.m255773v(C74592x.m234673a(interfaceC74591w), null, 1, null);
        c86053l.m270217q3(new SavePublicProfileSettingsMutation(contextInput, f354854a, m270138A()));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m270160t(C33747p c33747p) {
        c33747p.m100283f0();
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m270161u(C33747p c33747p) {
        C33747p.m100233b0(c33747p, AbstractC86032e.b.f354903b.m270177b(null), null, null, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m270162v(SocialConnectionsProfileSettingsSuccessFragment socialConnectionsProfileSettingsSuccessFragment, C86053l c86053l, C33747p c33747p, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m270157q(socialConnectionsProfileSettingsSuccessFragment, c86053l, c33747p, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m270163w(InterfaceC53426d3 interfaceC53426d3, C86053l c86053l, C33747p c33747p, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270156p(interfaceC53426d3, c86053l, c33747p, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @SuppressLint({"CoroutineCreationDuringComposition"})
    /* renamed from: x */
    public static final void m270164x(@NotNull final C2749h3 snackBarHostState, @NotNull final C86053l viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(snackBarHostState, "snackBarHostState");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1817673261);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(snackBarHostState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1817673261, i16, -1, "com.eg.shareduicomponents.connections.socialconnections.SaveSettingsToastMessage (PublicProfileSettings.kt:240)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            C18467w0.m46480b(C3519q2.m15206a(Modifier.INSTANCE, "publicProfileEgdsSnackBarTestTag"), snackBarHostState, EnumC68193r.f272842d, interfaceC3048aMo12172C, ((i16 << 3) & 112) | 390, 0);
            interfaceC3048aMo12172C.mo12271u(-2125738488);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel) | ((i16 & 14) == 4);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new d(viewModel, snackBarHostState, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C84086k.m264625d(coroutineScope, null, null, (Function2) objMo12199O2, 3, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ys1.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86022a1.m270165y(snackBarHostState, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m270165y(C2749h3 c2749h3, C86053l c86053l, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270164x(c2749h3, c86053l, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: z */
    public static final List<EGDSRadioButtonAttributes> m270166z(List<EgdsBasicRadioGroups.Option> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (EgdsBasicRadioGroups.Option option : list) {
                arrayList.add(new EGDSRadioButtonAttributes(option.getLabel(), option.getLabelSuffix(), option.getDescription(), !option.getDisabled()));
            }
        }
        return arrayList;
    }
}
