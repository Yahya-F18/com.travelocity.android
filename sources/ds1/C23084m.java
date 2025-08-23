package ds1;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages.MessageUiState;
import du3.C23268a;
import ge.EgdsHeading;
import java.util.List;
import kb3.EnumC39133a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.o20;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p396l2.C42759h;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62203e;
import qq1.C62931l;
import ur1.C76259f;
import ur1.C76269p;
import vb3.AbstractC77607a;
import vb3.AbstractC77610d;
import vb3.AbstractC77612f;
import xv3.InterfaceC84103o0;

/* compiled from: MessageCard.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u001an\u0010\u0010\u001a\u00020\f*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062%\u0010\u000e\u001a!\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\bj\u0002`\r2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\bH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u007f\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00142\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 \u001aC\u0010!\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010#\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0006H\u0003¢\u0006\u0004\b#\u0010$*B\b\u0000\u0010%\"\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\b2\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\b¨\u0006&"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/MessageUiState;", "items", "", "counter", "", "selectedItemId", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "item", "", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/MessageClick;", "onItemClick", "trackItemImpression", "p", "(Landroidx/compose/foundation/lazy/x;Ljava/util/List;ILjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/Modifier;", "modifier", "", "isRead", "imageUrl", "title", "location", "lastMessage", "timestamp", "contentDescription", "isSelected", "Lkotlin/Function0;", "trackImpression", "l", "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "i", "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "g", "(ZLjava/lang/String;Landroidx/compose/runtime/a;I)V", "MessageClick", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ds1.m */
/* loaded from: classes18.dex */
public final class C23084m {

    /* compiled from: MessageCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.MessageCardKt$SupplierMessageCard$1$1", m123675f = "MessageCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ds1.m$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f80102d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f80103e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f80103e = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f80103e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f80102d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f80103e.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: ds1.m$b */
    public static final class b extends Lambda implements Function1 {

        /* renamed from: d */
        public static final b f80104d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((MessageUiState) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(MessageUiState messageUiState) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: ds1.m$c */
    public static final class c extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f80105d;

        /* renamed from: e */
        public final /* synthetic */ List f80106e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function1 function1, List list) {
            super(1);
            this.f80105d = function1;
            this.f80106e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        @NotNull
        public final Object invoke(int i14) {
            return this.f80105d.invoke(this.f80106e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: ds1.m$d */
    public static final class d extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f80107d;

        /* renamed from: e */
        public final /* synthetic */ List f80108e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function1 function1, List list) {
            super(1);
            this.f80107d = function1;
            this.f80108e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f80107d.invoke(this.f80108e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: ds1.m$e */
    public static final class e extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f80109d;

        /* renamed from: e */
        public final /* synthetic */ int f80110e;

        /* renamed from: f */
        public final /* synthetic */ String f80111f;

        /* renamed from: g */
        public final /* synthetic */ Function1 f80112g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f80113h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List list, int i14, String str, Function1 function1, Function1 function12) {
            super(4);
            this.f80109d = list;
            this.f80110e = i14;
            this.f80111f = str;
            this.f80112g = function1;
            this.f80113h = function12;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) throws Resources.NotFoundException {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2);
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
            MessageUiState messageUiState = (MessageUiState) this.f80109d.get(i14);
            interfaceC3048a.mo12271u(-1475618571);
            Modifier modifierM7749i = InterfaceC2082c.m7749i(interfaceC2082c, Modifier.INSTANCE, null, null, null, 2, null);
            String strM223057b = C71330i.m223057b(C9130R.string.message_read_state, interfaceC3048a, 0);
            String strM223057b2 = C71330i.m223057b(C9130R.string.message_unread_state, interfaceC3048a, 0);
            if (messageUiState.getConversationType() == o20.f196771h) {
                interfaceC3048a.mo12271u(-1475331636);
                interfaceC3048a.mo12271u(1199337440);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(messageUiState) | interfaceC3048a.mo12268t(strM223057b) | interfaceC3048a.mo12268t(strM223057b2);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new f(messageUiState, strM223057b, strM223057b2);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifierM7749i, false, (Function1) objMo12199O, 1, null), "TripCollaborationMessageCard");
                boolean isRead = messageUiState.getIsRead();
                String iconToken = messageUiState.getIconToken();
                String title = messageUiState.getTitle();
                String location = messageUiState.getLocation();
                if (location == null) {
                    location = "";
                }
                String strM35937h = messageUiState.m35937h(interfaceC3048a, 0);
                String timestamp = messageUiState.getTimestamp();
                String str = timestamp != null ? timestamp : "";
                String str2 = location;
                String strM35935f = messageUiState.m35935f(interfaceC3048a, 0);
                String str3 = str;
                int i17 = this.f80110e;
                boolean zM123810e = Intrinsics.m123810e(messageUiState.getId(), this.f80111f);
                interfaceC3048a.mo12271u(1199363510);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f80112g) | interfaceC3048a.mo12203Q(messageUiState);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new g(this.f80112g, messageUiState);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                Function0 function0 = (Function0) objMo12199O2;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(1199365342);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f80113h) | interfaceC3048a.mo12203Q(messageUiState);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new h(this.f80113h, messageUiState);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C23091p0.m67633p(modifierM15206a, isRead, iconToken, title, str2, strM35937h, str3, strM35935f, i17, zM123810e, function0, (Function0) objMo12199O3, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1474289509);
                interfaceC3048a.mo12271u(1199370784);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(messageUiState) | interfaceC3048a.mo12268t(strM223057b) | interfaceC3048a.mo12268t(strM223057b2);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new i(messageUiState, strM223057b, strM223057b2);
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15206a2 = C3519q2.m15206a(C77028m.m241498f(modifierM7749i, false, (Function1) objMo12199O4, 1, null), "SupplierMessageCard");
                boolean isRead2 = messageUiState.getIsRead();
                String imageUrl = messageUiState.getImageUrl();
                String title2 = messageUiState.getTitle();
                String location2 = messageUiState.getLocation();
                String strM35937h2 = messageUiState.m35937h(interfaceC3048a, 0);
                String timestamp2 = messageUiState.getTimestamp();
                String strM35935f2 = messageUiState.m35935f(interfaceC3048a, 0);
                int i18 = this.f80110e;
                boolean zM123810e2 = Intrinsics.m123810e(messageUiState.getId(), this.f80111f);
                interfaceC3048a.mo12271u(1199396662);
                boolean zMo12268t3 = interfaceC3048a.mo12268t(this.f80112g) | interfaceC3048a.mo12203Q(messageUiState);
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = new j(this.f80112g, messageUiState);
                    interfaceC3048a.mo12187I(objMo12199O5);
                }
                Function0 function02 = (Function0) objMo12199O5;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(1199398494);
                boolean zMo12268t4 = interfaceC3048a.mo12268t(this.f80113h) | interfaceC3048a.mo12203Q(messageUiState);
                Object objMo12199O6 = interfaceC3048a.mo12199O();
                if (zMo12268t4 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O6 = new k(this.f80113h, messageUiState);
                    interfaceC3048a.mo12187I(objMo12199O6);
                }
                interfaceC3048a.mo12262r();
                C23084m.m67605l(modifierM15206a2, isRead2, imageUrl, title2, location2, strM35937h2, timestamp2, strM35935f2, i18, zM123810e2, function02, (Function0) objMo12199O6, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: MessageCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ds1.m$f */
    public static final class f implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ MessageUiState f80114d;

        /* renamed from: e */
        public final /* synthetic */ String f80115e;

        /* renamed from: f */
        public final /* synthetic */ String f80116f;

        public f(MessageUiState messageUiState, String str, String str2) {
            this.f80114d = messageUiState;
            this.f80115e = str;
            this.f80116f = str2;
        }

        /* renamed from: a */
        public final void m67611a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            C77035t.m241664t0(semantics, this.f80114d.getIsRead() ? this.f80115e : this.f80116f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m67611a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: MessageCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ds1.m$g */
    public static final class g implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<MessageUiState, Unit> f80117d;

        /* renamed from: e */
        public final /* synthetic */ MessageUiState f80118e;

        /* JADX WARN: Multi-variable type inference failed */
        public g(Function1<? super MessageUiState, Unit> function1, MessageUiState messageUiState) {
            this.f80117d = function1;
            this.f80118e = messageUiState;
        }

        /* renamed from: a */
        public final void m67612a() {
            this.f80117d.invoke(this.f80118e);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m67612a();
            return Unit.f159932a;
        }
    }

    /* compiled from: MessageCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ds1.m$h */
    public static final class h implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<MessageUiState, Unit> f80119d;

        /* renamed from: e */
        public final /* synthetic */ MessageUiState f80120e;

        /* JADX WARN: Multi-variable type inference failed */
        public h(Function1<? super MessageUiState, Unit> function1, MessageUiState messageUiState) {
            this.f80119d = function1;
            this.f80120e = messageUiState;
        }

        /* renamed from: a */
        public final void m67613a() {
            this.f80119d.invoke(this.f80120e);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m67613a();
            return Unit.f159932a;
        }
    }

    /* compiled from: MessageCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ds1.m$i */
    public static final class i implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ MessageUiState f80121d;

        /* renamed from: e */
        public final /* synthetic */ String f80122e;

        /* renamed from: f */
        public final /* synthetic */ String f80123f;

        public i(MessageUiState messageUiState, String str, String str2) {
            this.f80121d = messageUiState;
            this.f80122e = str;
            this.f80123f = str2;
        }

        /* renamed from: a */
        public final void m67614a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            C77035t.m241664t0(semantics, this.f80121d.getIsRead() ? this.f80122e : this.f80123f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m67614a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: MessageCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ds1.m$j */
    public static final class j implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<MessageUiState, Unit> f80124d;

        /* renamed from: e */
        public final /* synthetic */ MessageUiState f80125e;

        /* JADX WARN: Multi-variable type inference failed */
        public j(Function1<? super MessageUiState, Unit> function1, MessageUiState messageUiState) {
            this.f80124d = function1;
            this.f80125e = messageUiState;
        }

        /* renamed from: a */
        public final void m67615a() {
            this.f80124d.invoke(this.f80125e);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m67615a();
            return Unit.f159932a;
        }
    }

    /* compiled from: MessageCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ds1.m$k */
    public static final class k implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<MessageUiState, Unit> f80126d;

        /* renamed from: e */
        public final /* synthetic */ MessageUiState f80127e;

        /* JADX WARN: Multi-variable type inference failed */
        public k(Function1<? super MessageUiState, Unit> function1, MessageUiState messageUiState) {
            this.f80126d = function1;
            this.f80127e = messageUiState;
        }

        /* renamed from: a */
        public final void m67616a() {
            this.f80126d.invoke(this.f80127e);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m67616a();
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m67600g(final boolean z14, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(147202195);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(147202195, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.BadgeAndImage (MessageCard.kt:220)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "MessageCardBadgeAndImage");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-1611922976);
            if (!z14) {
                C7810a.m32195a(new AbstractC77610d.Notification(AbstractC77612f.a.f316525a, AbstractC77607a.b.f316455a), C3519q2.m15206a(companion, "Badge"), null, null, null, interfaceC3048aMo12172C, AbstractC77610d.Notification.f316504e | 24624, 12);
            }
            interfaceC3048aMo12172C.mo12262r();
            float fM48460s4 = c18518c.m48460s4(interfaceC3048aMo12172C, i16);
            C18399a0.m45666b(new AbstractC62206h.Remote(str, false, null, false, 14, null), C3519q2.m15206a(companion, "Image"), null, new AbstractC62205g.SizeValue(fM48460s4, fM48460s4, null), EnumC62199a.f247572i, new EGDSImageRoundCorner(EnumC62203e.f247605f, null, 2, null), null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 221232, 0, 8132);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ds1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23084m.m67601h(z14, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m67601h(boolean z14, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m67600g(z14, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m67602i(final Modifier modifier, final boolean z14, final String str, final String str2, final String str3, final String str4, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1182016628);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str4) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1182016628, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.Body (MessageCard.kt:177)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            float fM134762p = C42759h.m134762p(c18518c.m48469t5(interfaceC3048aMo12172C, i17) + c18518c.m48517z5(interfaceC3048aMo12172C, i17));
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "Body");
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12808k = companion.m12808k();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(fM134762p), bVarM12808k, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            EgdsHeading egdsHeading = new EgdsHeading(str2, um0.f202305l);
            EnumC39133a enumC39133a = EnumC39133a.f151750h;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM15206a2 = C3519q2.m15206a(companion3, "Title");
            interfaceC3048aMo12172C.mo12271u(-633480116);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ds1.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C23084m.m67603j((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C62931l.m195906b(C77028m.m241498f(modifierM15206a2, false, (Function1) objMo12199O, 1, null), egdsHeading, enumC39133a, null, 0, interfaceC3048aMo12172C, 384, 24);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(c18518c.m48469t5(interfaceC3048aMo12172C, i17)), companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            interfaceC3048aMo12172C.mo12271u(-1681800122);
            if (str3 == null || str3.length() == 0) {
                i16 = i15;
            } else {
                i16 = i15;
                C18465v0.m46468a(str3, new AbstractC52073a.c(z14 ? EnumC52076d.f208148e : EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(companion3, "FirstBodyItem"), C33529t.INSTANCE.m99604b(), 0, null, interfaceC3048aMo12172C, ((i15 >> 12) & 14) | 3456 | (AbstractC52073a.c.f208127f << 3), 48);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str4, new AbstractC52073a.c(z14 ? EnumC52076d.f208148e : EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(companion3, "SecondBodyItem"), C33529t.INSTANCE.m99604b(), (str3 == null || str3.length() == 0) ? 2 : 1, null, interfaceC3048aMo12172C, ((i16 >> 15) & 14) | 3456 | (AbstractC52073a.c.f208127f << 3), 32);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12271u(-633451107);
            if (str != null && str.length() != 0) {
                C18465v0.m46468a(str, new AbstractC52073a.a(null, null, 0, null, 15, null), C3519q2.m15206a(companion3, "Timestamp"), 0, 0, null, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | 384 | (AbstractC52073a.a.f208125f << 3), 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ds1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23084m.m67604k(modifier, z14, str, str2, str3, str4, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m67603j(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m67604k(Modifier modifier, boolean z14, String str, String str2, String str3, String str4, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m67602i(modifier, z14, str, str2, str3, str4, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m67605l(final Modifier modifier, final boolean z14, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final int i14, final boolean z15, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        int i18;
        long jM46865F0;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1962339646);
        if ((i15 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(str3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 196608) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(str4) ? 131072 : 65536;
        }
        if ((i15 & 1572864) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(str5) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i15 & 12582912) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(str6) ? 8388608 : 4194304;
        }
        if ((i15 & 100663296) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 67108864 : 33554432;
        }
        if ((i15 & 805306368) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z15) ? 536870912 : 268435456;
        }
        if ((i16 & 6) == 0) {
            i18 = i16 | (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2);
        } else {
            i18 = i16;
        }
        if ((i16 & 48) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 32 : 16;
        }
        int i19 = i18;
        if ((i17 & 306783379) == 306783378 && (i19 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1962339646, i17, i19, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.SupplierMessageCard (MessageCard.kt:144)");
            }
            boolean z16 = C76269p.m238947u(interfaceC3048aMo12172C, 0) && z15;
            Integer numValueOf = Integer.valueOf(i14);
            interfaceC3048aMo12172C.mo12271u(-179590774);
            boolean z17 = z16;
            boolean z18 = (i19 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z18 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(function02, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(numValueOf, (Function2) objMo12199O, interfaceC3048aMo12172C, (i17 >> 24) & 14);
            Modifier modifierM8471d = C2258n.m8471d(modifier, false, null, null, function0, 7, null);
            interfaceC3048aMo12172C.mo12271u(-179586651);
            boolean z19 = (29360128 & i17) == 8388608;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z19 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ds1.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C23084m.m67606m(str6, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(C77028m.m241498f(modifierM8471d, false, (Function1) objMo12199O2, 1, null), 0.0f, 1, null);
            if (z17) {
                interfaceC3048aMo12172C.mo12271u(-179581935);
                jM46865F0 = C18516a.f60310a.m47232T3(interfaceC3048aMo12172C, C18516a.f60311b);
            } else {
                interfaceC3048aMo12172C.mo12271u(-179580861);
                jM46865F0 = C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i24 = i17 >> 3;
            Modifier modifierM7347j = C1998d1.m7347j(C1882e.m6778d(modifierM7573h, jM46865F0, null, 2, null), C76259f.f309382a.m238918l(z14, interfaceC3048aMo12172C, (i24 & 14) | 48));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7347j);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            m67600g(z14, str, interfaceC3048aMo12172C, i24 & WebSocketProtocol.PAYLOAD_SHORT);
            m67602i(c2038p1.mo7511a(Modifier.INSTANCE, 1.0f, true), z14, str5, str2, str3, str4, interfaceC3048aMo12172C, (i17 & 458752) | (i17 & 112) | ((i17 >> 12) & 896) | (i17 & 7168) | (57344 & i17));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ds1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23084m.m67607n(modifier, z14, str, str2, str3, str4, str5, str6, i14, z15, function0, function02, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m67606m(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m67607n(Modifier modifier, boolean z14, String str, String str2, String str3, String str4, String str5, String str6, int i14, boolean z15, Function0 function0, Function0 function02, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m67605l(modifier, z14, str, str2, str3, str4, str5, str6, i14, z15, function0, function02, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m67609p(@NotNull InterfaceC2252x interfaceC2252x, @NotNull List<MessageUiState> items, int i14, String str, @NotNull Function1<? super MessageUiState, Unit> onItemClick, @NotNull Function1<? super MessageUiState, Unit> trackItemImpression) {
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Intrinsics.checkNotNullParameter(trackItemImpression, "trackItemImpression");
        interfaceC2252x.mo7967j(items.size(), new c(new Function1() { // from class: ds1.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C23084m.m67610q((MessageUiState) obj);
            }
        }, items), new d(b.f80104d, items), C76975c.m241306c(-632812321, true, new e(items, i14, str, onItemClick, trackItemImpression)));
    }

    /* renamed from: q */
    public static final Object m67610q(MessageUiState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }
}
