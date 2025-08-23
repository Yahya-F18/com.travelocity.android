package e02;

import android.content.res.Resources;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.EnumC7309j;
import com.expediagroup.egds.components.core.composables.C18412c0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import ge.EgdsSpannableList;
import ge.EgdsSpannableListItem;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.List;
import jo.DiscoveryAdditionalDescription;
import jo.DiscoveryDetailsList;
import jo.DiscoveryEGDSTextIconList;
import jo.DiscoveryIcon;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qr1.C62963h;
import uc3.AbstractC75457i;
import uc3.AbstractC75458j;
import uc3.EGDSListAttributes;
import uc3.EGDSListItemView;

/* compiled from: DiscoveryDetailsList.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a;\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0013\u001a\u00020\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0018\u001a\u00020\u0017*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a5\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001c\u0010\u0011\u001a=\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a?\u0010\"\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\"\u0010#\u001a5\u0010%\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020$0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b%\u0010\u0011\u001a%\u0010&\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b&\u0010'\u001a%\u0010(\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b(\u0010'\u001a/\u0010+\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020)H\u0003¢\u0006\u0004\b+\u0010,\u001a/\u0010-\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020)H\u0003¢\u0006\u0004\b-\u0010,\u001a'\u0010/\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020.2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b/\u00100\u001a1\u00103\u001a\u00020\n2\u0006\u00101\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00102\u001a\u00020)2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b3\u00104\u001a'\u00106\u001a\u00020\n2\u0006\u00105\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00102\u001a\u00020)H\u0003¢\u0006\u0004\b6\u00107\u001a;\u0010:\u001a\u00020\n2\u0006\u00108\u001a\u00020\u00042\b\b\u0002\u00109\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00102\u001a\u00020)2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b:\u0010;¨\u0006<"}, m122960d2 = {"Ljo/s3;", "data", "Lc02/j;", ListElement.JSON_PROPERTY_ORIENTATION, "", "singleCardIdentifier", "Landroidx/compose/ui/Modifier;", "modifier", "", "shouldFocusIndividualComponents", "", "A", "(Ljo/s3;Lc02/j;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "", "Lge/h7$a;", "list", "K", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", "Luc3/j;", "T", "(Ljava/util/List;Ljava/lang/String;)Luc3/j;", "Lge/k7;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Luc3/h;", "S", "(Lge/k7;Ljava/lang/String;)Luc3/h;", "Ljo/s3$f;", "items", "p", "Ljo/k4$b;", "M", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lc02/j;Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", "Ljo/s3$a;", "additionalDescription", "E", "(Ljo/s3$a;Landroidx/compose/ui/Modifier;Ljava/util/List;Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", "Ljo/s3$e;", "O", "G", "(Ljava/util/List;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "I", "", "detailIndexOffset", "Q", "(Ljava/util/List;Ljava/lang/String;ILandroidx/compose/runtime/a;II)V", "C", "Ljo/s3$m;", "y", "(Landroidx/compose/ui/Modifier;Ljo/s3$m;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "item", "detailIndex", "r", "(Ljo/k4$b;Ljava/lang/String;ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "token", "t", "(Ljava/lang/String;Ljava/lang/String;ILandroidx/compose/runtime/a;I)V", TextNodeElement.JSON_PROPERTY_TEXT, "accessibilityText", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e02.p */
/* loaded from: classes19.dex */
public final class C23804p {

    /* compiled from: DiscoveryDetailsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e02.p$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsSpannableListItem f83456d;

        /* renamed from: e */
        public final /* synthetic */ String f83457e;

        public a(EgdsSpannableListItem egdsSpannableListItem, String str) {
            this.f83456d = egdsSpannableListItem;
            this.f83457e = str;
        }

        /* renamed from: a */
        public final void m69934a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-844057896, i14, -1, "com.eg.shareduicomponents.discovery.detailslist.convertToListItemView.<anonymous> (DiscoveryDetailsList.kt:127)");
            }
            C9098x.m35887w(this.f83456d.getText().getEgdsSpannableText(), C3519q2.m15206a(Modifier.INSTANCE, "Details List text " + this.f83457e), null, null, null, null, null, interfaceC3048a, 0, 124);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m69934a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011f  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m69888A(@org.jetbrains.annotations.NotNull final jo.DiscoveryDetailsList r16, @org.jetbrains.annotations.NotNull final c02.EnumC7309j r17, @org.jetbrains.annotations.NotNull final java.lang.String r18, androidx.compose.p019ui.Modifier r19, boolean r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e02.C23804p.m69888A(jo.s3, c02.j, java.lang.String, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m69889B(DiscoveryDetailsList discoveryDetailsList, EnumC7309j enumC7309j, String str, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m69888A(discoveryDetailsList, enumC7309j, str, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m69890C(final java.util.List<jo.DiscoveryEGDSTextIconList.ListItem> r19, final java.lang.String r20, int r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e02.C23804p.m69890C(java.util.List, java.lang.String, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m69891D(List list, String str, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m69890C(list, str, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m69892E(final DiscoveryDetailsList.AdditionalDescription additionalDescription, final Modifier modifier, final List<DiscoveryEGDSTextIconList.ListItem> list, String str, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        DiscoveryAdditionalDescription discoveryAdditionalDescription;
        DiscoveryAdditionalDescription.OnEGDSText onEGDSText;
        final String str2 = str;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1117469465);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(additionalDescription) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1117469465, i16, -1, "com.eg.shareduicomponents.discovery.detailslist.DiscoveryEnrichedList (DiscoveryDetailsList.kt:194)");
            }
            String text = (additionalDescription == null || (discoveryAdditionalDescription = additionalDescription.getDiscoveryAdditionalDescription()) == null || (onEGDSText = discoveryAdditionalDescription.getOnEGDSText()) == null) ? null : onEGDSText.getText();
            if (text == null) {
                text = "";
            }
            Modifier modifierM6657c = FocusableKt.m6657c(modifier, z14, null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6657c);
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
            m69929v(text, null, str2, 0, null, interfaceC3048aMo12172C, ((i16 >> 3) & 896) | 3072, 18);
            str2 = str2;
            m69894G(list, str2, interfaceC3048aMo12172C, (i16 >> 6) & WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e02.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23804p.m69893F(additionalDescription, modifier, list, str2, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m69893F(DiscoveryDetailsList.AdditionalDescription additionalDescription, Modifier modifier, List list, String str, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m69892E(additionalDescription, modifier, list, str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m69894G(final List<DiscoveryEGDSTextIconList.ListItem> list, String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(115963995);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(115963995, i15, -1, "com.eg.shareduicomponents.discovery.detailslist.DiscoveryFirstTwoHorizontalDetailsList (DiscoveryDetailsList.kt:245)");
            }
            int size = list.size();
            if (size == 1) {
                interfaceC3048aMo12172C.mo12271u(1655152146);
                str2 = str;
                m69925r(list.get(0), str2, 0, null, interfaceC3048aMo12172C, (i15 & 112) | 384, 8);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else if (size != 2) {
                interfaceC3048aMo12172C.mo12271u(1655529106);
                int i16 = i15 & 112;
                str2 = str;
                m69890C(list.subList(0, 2), str2, 0, interfaceC3048aMo12172C, i16, 4);
                m69904Q(list.subList(2, list.size()), str2, 2, interfaceC3048aMo12172C, i16 | 384, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1655344067);
                str2 = str;
                m69890C(list.subList(0, 2), str2, 0, interfaceC3048aMo12172C, i15 & 112, 4);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e02.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23804p.m69895H(list, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m69895H(List list, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m69894G(list, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m69896I(final List<DiscoveryEGDSTextIconList.ListItem> list, String str, InterfaceC3048a interfaceC3048a, final int i14) {
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-657706121);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-657706121, i15, -1, "com.eg.shareduicomponents.discovery.detailslist.DiscoveryHorizontalDetailsList (DiscoveryDetailsList.kt:278)");
            }
            int i16 = 0;
            for (Object obj : CollectionsKt.m123335i0(list, 2)) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                m69890C((List) obj, str, i16 * 2, interfaceC3048aMo12172C, i15 & 112, 0);
                i16 = i17;
            }
            str2 = str;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e02.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C23804p.m69897J(list, str2, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m69897J(List list, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m69896I(list, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m69898K(@NotNull final Modifier modifier, @NotNull final List<EgdsSpannableList.Item> list, @NotNull final String singleCardIdentifier, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(singleCardIdentifier, "singleCardIdentifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1728388211);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(singleCardIdentifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1728388211, i15, -1, "com.eg.shareduicomponents.discovery.detailslist.DiscoverySpannableTextList (DiscoveryDetailsList.kt:103)");
            }
            C18412c0.m45797c(new EGDSListAttributes(new AbstractC75457i.List2(false, 1, null), m69907T(list, singleCardIdentifier)), FocusableKt.m6657c(C3519q2.m15206a(modifier, "SpannableTextList"), z14, null, 2, null), interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e02.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23804p.m69899L(modifier, list, singleCardIdentifier, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m69899L(Modifier modifier, List list, String str, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m69898K(modifier, list, str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x017b  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m69900M(final androidx.compose.p019ui.Modifier r9, java.util.List<jo.DiscoveryEGDSTextIconList.ListItem> r10, final c02.EnumC7309j r11, java.lang.String r12, final boolean r13, androidx.compose.runtime.InterfaceC3048a r14, final int r15) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e02.C23804p.m69900M(androidx.compose.ui.Modifier, java.util.List, c02.j, java.lang.String, boolean, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: N */
    public static final Unit m69901N(Modifier modifier, List list, EnumC7309j enumC7309j, String str, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m69900M(modifier, list, enumC7309j, str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m69902O(final Modifier modifier, final List<DiscoveryDetailsList.ListItem1> list, String str, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-847337788);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-847337788, i15, -1, "com.eg.shareduicomponents.discovery.detailslist.DiscoveryUnorderedList (DiscoveryDetailsList.kt:218)");
            }
            DiscoveryDetailsList.OnEGDSTextIconListItem onEGDSTextIconListItem = ((DiscoveryDetailsList.ListItem1) CollectionsKt.m123361v0(list)).getOnEGDSTextIconListItem();
            DiscoveryDetailsList.OnEGDSTextStandardListItem onEGDSTextStandardListItem = ((DiscoveryDetailsList.ListItem1) CollectionsKt.m123361v0(list)).getOnEGDSTextStandardListItem();
            String text = onEGDSTextStandardListItem != null ? onEGDSTextStandardListItem.getText() : null;
            if (onEGDSTextIconListItem != null) {
                interfaceC3048aMo12172C.mo12271u(869588896);
                m69932y(FocusableKt.m6657c(modifier, z14, null, 2, null), onEGDSTextIconListItem, str, interfaceC3048aMo12172C, i15 & 896);
                interfaceC3048aMo12172C.mo12262r();
                str2 = str;
            } else if (text == null || StringsKt.m130339n0(text)) {
                str2 = str;
                interfaceC3048aMo12172C.mo12271u(870136852);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(869873352);
                str2 = str;
                m69929v(text, null, str2, 0, FocusableKt.m6657c(modifier, z14, null, 2, null), interfaceC3048aMo12172C, (i15 & 896) | 3072, 2);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final String str3 = str2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e02.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23804p.m69903P(modifier, list, str3, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m69903P(Modifier modifier, List list, String str, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m69902O(modifier, list, str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m69904Q(final List<DiscoveryEGDSTextIconList.ListItem> list, final String str, int i14, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-925423288);
        if ((i16 & 1) != 0) {
            i17 = i15 | 6;
        } else if ((i15 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        if ((i16 & 2) != 0) {
            i17 |= 48;
        } else if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        int i18 = i16 & 4;
        if (i18 != 0) {
            i17 |= 384;
        } else if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            int i19 = 0;
            if (i18 != 0) {
                i14 = 0;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-925423288, i17, -1, "com.eg.shareduicomponents.discovery.detailslist.DiscoveryVerticalDetailsList (DiscoveryDetailsList.kt:293)");
            }
            for (Object obj : list) {
                int i24 = i19 + 1;
                if (i19 < 0) {
                    C41063f.m123537x();
                }
                m69925r((DiscoveryEGDSTextIconList.ListItem) obj, str, i19 + i14, null, interfaceC3048aMo12172C, i17 & 112, 8);
                i19 = i24;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final int i25 = i14;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e02.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C23804p.m69905R(list, str, i25, i15, i16, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m69905R(List list, String str, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m69904Q(list, str, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final EGDSListItemView m69906S(EgdsSpannableListItem egdsSpannableListItem, String str) {
        return new EGDSListItemView(true, C76975c.m241306c(-844057896, true, new a(egdsSpannableListItem, str)));
    }

    /* renamed from: T */
    public static final AbstractC75458j m69907T(List<EgdsSpannableList.Item> list, String str) {
        List<EgdsSpannableList.Item> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        int i14 = 0;
        for (Object obj : list2) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            arrayList.add(m69906S(((EgdsSpannableList.Item) obj).getEgdsSpannableListItem(), str + TypeaheadConstants.DOT_VALUE + i14));
            i14 = i15;
        }
        return new AbstractC75458j.b(arrayList);
    }

    /* renamed from: p */
    public static final void m69923p(final Modifier modifier, final List<DiscoveryDetailsList.ListItem> list, final String str, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-29308749);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        String str2 = str;
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-29308749, i15, -1, "com.eg.shareduicomponents.discovery.detailslist.DiscoveryBulletedList (DiscoveryDetailsList.kt:140)");
            }
            Modifier modifierM6657c = FocusableKt.m6657c(modifier, z14, null, 2, null);
            int i16 = 0;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6657c);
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
            interfaceC3048aMo12172C.mo12271u(-1193006049);
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                DiscoveryDetailsList.ListItem listItem = (DiscoveryDetailsList.ListItem) obj;
                m69929v("• " + listItem.getText(), listItem.getText(), str2, i16, null, interfaceC3048aMo12172C, i15 & 896, 16);
                str2 = str;
                i16 = i17;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e02.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C23804p.m69924q(modifier, list, str, z14, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m69924q(Modifier modifier, List list, String str, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m69923p(modifier, list, str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m69925r(final jo.DiscoveryEGDSTextIconList.ListItem r13, final java.lang.String r14, final int r15, androidx.compose.p019ui.Modifier r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e02.C23804p.m69925r(jo.k4$b, java.lang.String, int, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m69926s(DiscoveryEGDSTextIconList.ListItem listItem, String str, int i14, Modifier modifier, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m69925r(listItem, str, i14, modifier, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m69927t(final String str, final String str2, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1309123975);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1309123975, i16, -1, "com.eg.shareduicomponents.discovery.detailslist.DiscoveryDetailIcon (DiscoveryDetailsList.kt:380)");
            }
            Integer numM195972m = C62963h.m195972m(str, "icon__", interfaceC3048aMo12172C, (i16 & 14) | 48, 0);
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                EnumC59867a enumC59867a = EnumC59867a.f237975f;
                int i17 = C18515R.color.icon__primary__text_color;
                C18470y.m46500a(iIntValue, enumC59867a, C3519q2.m15206a(Modifier.INSTANCE, "Details List icon " + str2 + TypeaheadConstants.DOT_VALUE + i14), null, Integer.valueOf(i17), interfaceC3048aMo12172C, 48, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e02.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23804p.m69928u(str, str2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m69928u(String str, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m69927t(str, str2, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m69929v(final java.lang.String r22, java.lang.String r23, final java.lang.String r24, final int r25, androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e02.C23804p.m69929v(java.lang.String, java.lang.String, java.lang.String, int, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m69930w(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m69931x(String str, String str2, String str3, int i14, Modifier modifier, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m69929v(str, str2, str3, i14, modifier, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m69932y(final Modifier modifier, final DiscoveryDetailsList.OnEGDSTextIconListItem onEGDSTextIconListItem, String str, InterfaceC3048a interfaceC3048a, final int i14) {
        final String str2;
        DiscoveryDetailsList.Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-667313233);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onEGDSTextIconListItem) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-667313233, i15, -1, "com.eg.shareduicomponents.discovery.detailslist.DiscoveryDetailsIconsRow (DiscoveryDetailsList.kt:326)");
            }
            int i16 = 0;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            str2 = str;
            m69929v(onEGDSTextIconListItem.getText(), null, str2, 0, null, interfaceC3048aMo12172C, (i15 & 896) | 3072, 18);
            DiscoveryDetailsList.NestedLevelOneList nestedLevelOneList = onEGDSTextIconListItem.getNestedLevelOneList();
            List<DiscoveryDetailsList.Item> listM112385a = nestedLevelOneList != null ? nestedLevelOneList.m112385a() : null;
            interfaceC3048aMo12172C.mo12271u(-1316468013);
            if (listM112385a != null) {
                for (Object obj : listM112385a) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    DiscoveryDetailsList.OnEGDSNestedLevelOneIconListItem onEGDSNestedLevelOneIconListItem = ((DiscoveryDetailsList.Item) obj).getOnEGDSNestedLevelOneIconListItem();
                    DiscoveryIcon discoveryIcon = (onEGDSNestedLevelOneIconListItem == null || (icon = onEGDSNestedLevelOneIconListItem.getIcon()) == null) ? null : icon.getDiscoveryIcon();
                    interfaceC3048aMo12172C.mo12271u(-1316464086);
                    if (discoveryIcon != null) {
                        m69927t(discoveryIcon.getToken(), str2, i17, interfaceC3048aMo12172C, (i15 >> 3) & 112);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    i16 = i17;
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e02.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C23804p.m69933z(modifier, onEGDSTextIconListItem, str2, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m69933z(Modifier modifier, DiscoveryDetailsList.OnEGDSTextIconListItem onEGDSTextIconListItem, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m69932y(modifier, onEGDSTextIconListItem, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
