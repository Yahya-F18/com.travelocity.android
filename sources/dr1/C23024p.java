package dr1;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.destination.navigation.ScreenKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.clickstream.serde.Key;
import com.p063eg.shareduicomponents.common.C9064R;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import du3.C23268a;
import java.util.List;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.p482ws.WebSocketProtocol;
import p607t1.C71330i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;
import yq1.C85917e;
import yq1.DynamicMapEventMetadata;
import zw.PlaceCardDetailsQuery;

/* compiled from: PlaceCard.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u001aK\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a3\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u00020\u0002*\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "Lyq1/b;", Key.METADATA, "Luz2/d;", "Lzw/a$c;", "result", "Lkotlin/Function0;", "", "onCardClose", "n", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lyq1/b;Luz2/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "data", "eventingMetadata", "o", "(Landroidx/compose/ui/Modifier;Lzw/a$c;Lyq1/b;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lzw/a$h;", "y", "(Landroidx/compose/ui/Modifier;Lzw/a$h;Landroidx/compose/runtime/a;I)V", TextNodeElement.JSON_PROPERTY_TEXT, "D", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "A", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "H", "(Lzw/a$c;)Ljava/lang/String;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dr1.p */
/* loaded from: classes18.dex */
public final class C23024p {

    /* compiled from: PlaceCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dr1.p$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PlaceCardDetailsQuery.PlaceCardDetails f79729d;

        public a(PlaceCardDetailsQuery.PlaceCardDetails placeCardDetails) {
            this.f79729d = placeCardDetails;
        }

        /* renamed from: a */
        public final void m67432a(InterfaceC3048a interfaceC3048a, int i14) {
            Modifier.Companion companion;
            PlaceCardDetailsQuery.PlaceCardDetails placeCardDetails;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-576799043, i14, -1, "com.eg.shareduicomponents.common.map.placecard.PlaceCard.<anonymous>.<anonymous> (PlaceCard.kt:150)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion2, 0.0f, 1, null);
            PlaceCardDetailsQuery.PlaceCardDetails placeCardDetails2 = this.f79729d;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            PlaceCardDetailsQuery.Media media = placeCardDetails2.getMedia();
            Image image = media != null ? media.getImage() : null;
            String strM120543g = image != null ? image.m120543g() : null;
            boolean z14 = strM120543g == null || StringsKt.m130339n0(strM120543g);
            interfaceC3048a.mo12271u(-1093262650);
            if (z14 || image == null) {
                companion = companion2;
                placeCardDetails = placeCardDetails2;
            } else {
                placeCardDetails = placeCardDetails2;
                companion = companion2;
                C18399a0.m45666b(new AbstractC62206h.Remote(image.m120543g(), false, null, false, 14, null), C3519q2.m15206a(C2043r1.m7569d(C2043r1.m7572g(companion2, 0.3f), 0.0f, 1, null), "PLACE_CARD_IMAGE"), image.m120541e(), null, null, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a, 1572912, 0, 8120);
            }
            interfaceC3048a.mo12262r();
            C23024p.m67430y(C3519q2.m15206a(C1882e.m6778d(C2043r1.m7569d(C2043r1.m7572g(companion, 1.0f), 0.0f, 1, null), C18516a.f60310a.m47206S3(interfaceC3048a, C18516a.f60311b), null, 2, null), "PLACE_CARD_CONTENT"), placeCardDetails, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m67432a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PlaceCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.placecard.PlaceCardKt$PlaceCard$4$2$1", m123675f = "PlaceCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dr1.p$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f79730d;

        /* renamed from: e */
        public final /* synthetic */ DynamicMapEventMetadata f79731e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f79732f;

        /* renamed from: g */
        public final /* synthetic */ String f79733g;

        /* renamed from: h */
        public final /* synthetic */ PlaceCardDetailsQuery.Data f79734h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(DynamicMapEventMetadata dynamicMapEventMetadata, InterfaceC74590v interfaceC74590v, String str, PlaceCardDetailsQuery.Data data, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f79731e = dynamicMapEventMetadata;
            this.f79732f = interfaceC74590v;
            this.f79733g = str;
            this.f79734h = data;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f79731e, this.f79732f, this.f79733g, this.f79734h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f79730d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            DynamicMapEventMetadata dynamicMapEventMetadata = this.f79731e;
            if (dynamicMapEventMetadata != null) {
                C85917e.m269753h(this.f79732f, dynamicMapEventMetadata, this.f79733g, true, C23024p.m67405H(this.f79734h));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final void m67398A(Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        final Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-293579853);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-293579853, i16, -1, "com.eg.shareduicomponents.common.map.placecard.PlaceCardLoading (PlaceCard.kt:245)");
            }
            final String strM223057b = C71330i.m223057b(C9064R.string.place_card_loading_accessibility, interfaceC3048aMo12172C, 0);
            Modifier modifierM12843a = C3080h.m12843a(C1882e.m6778d(C2043r1.m7571f(modifier3, 0.0f, 1, null), C18516a.f60310a.m47206S3(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), C2329e.m8720d(C18518c.f60317a.m48115B0(interfaceC3048aMo12172C, C18518c.f60318b)));
            interfaceC3048aMo12172C.mo12271u(2108289027);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM223057b);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: dr1.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C23024p.m67399B(strM223057b, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C23009a.f79674a.m67388f(), 2, null), null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null), C3519q2.m15206a(C77028m.m241498f(modifierM12843a, false, (Function1) objMo12199O, 1, null), "PLACE_CARD_LOADING"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dr1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23024p.m67400C(modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m67399B(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m67400C(Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m67398A(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m67401D(final Modifier modifier, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1591630427);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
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
                C3049b.m12472S(1591630427, i15, -1, "com.eg.shareduicomponents.common.map.placecard.PlaceCardText (PlaceCard.kt:233)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.b(null, null, 0, null, 15, null), modifier, 0, 0, null, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | (AbstractC52073a.b.f208126f << 3) | ((i15 << 6) & 896), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dr1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23024p.m67402E(modifier, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m67402E(Modifier modifier, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m67401D(modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final String m67405H(PlaceCardDetailsQuery.Data data) {
        List listM123516c = C41062e.m123516c();
        PlaceCardDetailsQuery.PlaceCardDetails placeCardDetails = data.getPlaceCardDetails();
        if ((placeCardDetails != null ? placeCardDetails.getTitle() : null) == null) {
            listM123516c.add("title");
        }
        PlaceCardDetailsQuery.PlaceCardDetails placeCardDetails2 = data.getPlaceCardDetails();
        if ((placeCardDetails2 != null ? placeCardDetails2.getSubtitle() : null) == null) {
            listM123516c.add(NotificationMessage.NOTIF_KEY_SUB_TITLE);
        }
        PlaceCardDetailsQuery.PlaceCardDetails placeCardDetails3 = data.getPlaceCardDetails();
        if ((placeCardDetails3 != null ? placeCardDetails3.getDescription() : null) == null) {
            listM123516c.add("description");
        }
        PlaceCardDetailsQuery.PlaceCardDetails placeCardDetails4 = data.getPlaceCardDetails();
        if ((placeCardDetails4 != null ? placeCardDetails4.getMedia() : null) == null) {
            listM123516c.add("media");
        }
        PlaceCardDetailsQuery.PlaceCardDetails placeCardDetails5 = data.getPlaceCardDetails();
        if ((placeCardDetails5 != null ? placeCardDetails5.getFooterText() : null) == null) {
            listM123516c.add("footer text");
        }
        List listM123514a = C41062e.m123514a(listM123516c);
        if (listM123514a.isEmpty()) {
            return "";
        }
        return "missing " + CollectionsKt.m123302E0(listM123514a, ", ", null, null, 0, null, null, 62, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0208  */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m67419n(androidx.compose.p019ui.Modifier r24, java.lang.String r25, yq1.DynamicMapEventMetadata r26, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<zw.PlaceCardDetailsQuery.Data> r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dr1.C23024p.m67419n(androidx.compose.ui.Modifier, java.lang.String, yq1.b, uz2.d, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m67420o(androidx.compose.p019ui.Modifier r26, final zw.PlaceCardDetailsQuery.Data r27, final yq1.DynamicMapEventMetadata r28, final java.lang.String r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dr1.C23024p.m67420o(androidx.compose.ui.Modifier, zw.a$c, yq1.b, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m67421p(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m67422q(C3143y c3143y, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c3143y.m13095g();
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m67423r(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 1.0f);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m67424s(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 2.0f);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m67425t(Modifier modifier, String str, DynamicMapEventMetadata dynamicMapEventMetadata, AbstractC76863d abstractC76863d, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m67419n(modifier, str, dynamicMapEventMetadata, abstractC76863d, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m67426u(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 0.0f);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m67427v(Modifier modifier, String str, DynamicMapEventMetadata dynamicMapEventMetadata, AbstractC76863d abstractC76863d, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m67419n(modifier, str, dynamicMapEventMetadata, abstractC76863d, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m67428w(Modifier modifier, PlaceCardDetailsQuery.Data data, DynamicMapEventMetadata dynamicMapEventMetadata, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m67420o(modifier, data, dynamicMapEventMetadata, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m67429x(Modifier modifier, PlaceCardDetailsQuery.Data data, DynamicMapEventMetadata dynamicMapEventMetadata, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m67420o(modifier, data, dynamicMapEventMetadata, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m67430y(final Modifier modifier, final PlaceCardDetailsQuery.PlaceCardDetails placeCardDetails, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1481797231);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(placeCardDetails) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1481797231, i15, -1, "com.eg.shareduicomponents.common.map.placecard.PlaceCardContent (PlaceCard.kt:198)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifier, c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18465v0.m46468a(placeCardDetails.getTitle().getText(), new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(companion2, "PLACE_CARD_TITLE"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 384, 56);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48517z5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            PlaceCardDetailsQuery.Subtitle subtitle = placeCardDetails.getSubtitle();
            String text = subtitle != null ? subtitle.getText() : null;
            interfaceC3048aMo12172C.mo12271u(-236697093);
            if (text != null) {
                m67401D(C3519q2.m15206a(companion2, "PLACE_CARD_SUBTITLE"), text, interfaceC3048aMo12172C, 6);
                C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48517z5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            PlaceCardDetailsQuery.Description description = placeCardDetails.getDescription();
            String text2 = description != null ? description.getText() : null;
            interfaceC3048aMo12172C.mo12271u(-236689500);
            if (text2 != null) {
                m67401D(C3519q2.m15206a(companion2, "PLACE_CARD_DESCRIPTION"), text2, interfaceC3048aMo12172C, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(InterfaceC2039q.m7546b(c2044s, companion2, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
            PlaceCardDetailsQuery.FooterText footerText = placeCardDetails.getFooterText();
            String text3 = footerText != null ? footerText.getText() : null;
            interfaceC3048aMo12172C.mo12271u(-236682497);
            if (text3 != null) {
                m67401D(C3519q2.m15206a(companion2, "PLACE_CARD_FOOTER"), text3, interfaceC3048aMo12172C, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dr1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23024p.m67431z(modifier, placeCardDetails, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m67431z(Modifier modifier, PlaceCardDetailsQuery.PlaceCardDetails placeCardDetails, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m67430y(modifier, placeCardDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
