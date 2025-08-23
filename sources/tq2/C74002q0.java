package tq2;

import ab3.C0438i;
import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18445n0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.p063eg.shareduicomponents.pricesummary.AbstractC9428u1;
import ge.EgdsIconRating;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jd3.CellBorder;
import jd3.EGDSTableDataItem;
import ke.Image;
import ke.UITertiaryButton;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.C43635d;
import ld3.EnumC43634c;
import md0.e02;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p497oy.LodgingCardGuestRating;
import p497oy.LodgingCardRating;
import p497oy.LodgingGalleryCarousel;
import p497oy.LodgingMediaItem;
import p497oy.LodgingPriceSection;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qq1.C62919e0;
import qr1.C62959d;
import qr1.C62963h;
import re.CompareCellContentFragment;
import re.CompareMediaRowFragment;
import re.ComparePhraseFragment;
import re.CompareRemoveRowFragment;
import re.CompareTextItemsFragment;
import re.CompareViewRowFragment;
import re.EgdsStylizedTextFragment;
import re.IconFragment;
import re.UiGraphicFragment;
import s72.C68031g;
import s72.C68032h;
import tq2.C74002q0;
import tz2.InterfaceC74590v;
import uq2.C76241a;
import vq1.C78233p;
import vq1.ComposableSize;
import vq2.C78248j;
import vq2.TableHeaderDataSource;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import yq2.C85950d;

/* compiled from: CompareTableCell.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001:\u0003z~\u007fB#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ[\u0010\u0017\u001a#\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00160\u00112\u0006\u0010\u000b\u001a\u00020\n2!\b\u0002\u0010\u0010\u001a\u001b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f¢\u0006\u0002\b\u000fH\u0000¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010!\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0012H\u0003¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020#2\u0006\u0010 \u001a\u00020\u0003H\u0003¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020&2\u0006\u0010 \u001a\u00020\u0003H\u0003¢\u0006\u0004\b'\u0010(J9\u0010-\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u001b2\b\u0010*\u001a\u0004\u0018\u00010\u001b2\u0006\u0010+\u001a\u00020\u00032\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016H\u0003¢\u0006\u0004\b-\u0010.J#\u00100\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020/2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\b0\u00101J%\u00104\u001a\u00020\u000e2\b\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\b4\u00105J+\u00109\u001a\u00020\u000e2\u000e\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u000107062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\b9\u0010:J\u0019\u0010=\u001a\u00020\u000e2\b\u0010<\u001a\u0004\u0018\u00010;H\u0003¢\u0006\u0004\b=\u0010>J)\u0010C\u001a\u00020\u000e2\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020\u001b2\b\u0010B\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\bC\u0010DJ\u0019\u0010G\u001a\u00020\u000e2\b\u0010F\u001a\u0004\u0018\u00010EH\u0003¢\u0006\u0004\bG\u0010HJ%\u0010K\u001a\u00020\u000e2\b\u0010J\u001a\u0004\u0018\u00010I2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\bK\u0010LJ%\u0010O\u001a\u00020\u000e2\b\u0010N\u001a\u0004\u0018\u00010M2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\bO\u0010PJ%\u0010R\u001a\u00020\u000e2\b\u0010N\u001a\u0004\u0018\u00010Q2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\bR\u0010SJ`\u0010[\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020T2\u0006\u0010U\u001a\u00020\u001b2\b\b\u0002\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020\u00032\b\b\u0002\u0010Y\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u001b\b\u0002\u0010Z\u001a\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0011¢\u0006\u0002\b\u000fH\u0003¢\u0006\u0004\b[\u0010\\J%\u0010^\u001a\u00020\u000e2\b\u0010N\u001a\u0004\u0018\u00010]2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\b^\u0010_J%\u0010b\u001a\u00020\u000e2\b\u0010a\u001a\u0004\u0018\u00010`2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\bb\u0010cJ\u0017\u0010f\u001a\u00020\u000e2\u0006\u0010e\u001a\u00020dH\u0003¢\u0006\u0004\bf\u0010gJ\u001f\u0010j\u001a\u00020\u001b2\u000e\u0010i\u001a\n\u0012\u0004\u0012\u00020h\u0018\u000106H\u0002¢\u0006\u0004\bj\u0010kJ\u0017\u0010m\u001a\u00020l2\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\bm\u0010nJ\u0019\u0010q\u001a\u0004\u0018\u00010p2\u0006\u0010o\u001a\u00020lH\u0003¢\u0006\u0004\bq\u0010rJ\u0017\u0010t\u001a\u00020s2\u0006\u0010o\u001a\u00020lH\u0003¢\u0006\u0004\bt\u0010uJ#\u0010x\u001a\b\u0012\u0004\u0012\u00020v062\f\u0010w\u001a\b\u0012\u0004\u0012\u00020v06H\u0002¢\u0006\u0004\bx\u0010yR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}¨\u0006\u0084\u0001²\u0006\u000f\u0010\u0080\u0001\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0081\u0001\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0082\u0001\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0083\u0001\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ltq2/q0;", "", "", "", "Lmd0/e02;", "rowThemeMap", "Lyq2/d;", "compareTableViewModel", "<init>", "(Ljava/util/Map;Lyq2/d;)V", "Ll2/h;", "cellWidth", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/k;", "", "Lkotlin/ExtensionFunctionType;", "carouselOverlay", "Lkotlin/Function1;", "Ljd3/j;", "Lkotlin/ParameterName;", "name", "dataItem", "Lkotlin/Function0;", "u1", "(FLkotlin/jvm/functions/Function4;)Lkotlin/jvm/functions/Function1;", "Lvq2/k;", "data", "", "columnHeader", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "(Lvq2/k;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lvq2/j;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "b1", "(Lvq2/j;Ljava/lang/String;ILjd3/j;Landroidx/compose/runtime/a;I)V", "Lre/jj;", "Z", "(Lre/jj;ILandroidx/compose/runtime/a;I)V", "Lre/ti;", "T", "(Lre/ti;ILandroidx/compose/runtime/a;I)V", PillElement.JSON_PROPERTY_LABEL, ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "buttonTypeOrdinal", "onClick", "Q", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lre/uh;", "j0", "(Lre/uh;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lre/ej;", "fragment", "X", "(Lre/ej;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "", "Lre/ej$b;", "items", "u0", "(Ljava/util/List;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lge/c9;", "textFrag", "W0", "(Lge/c9;Landroidx/compose/runtime/a;I)V", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "actionId", Constants.HOTEL_FILTER_ACCESSIBILITY, "l0", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lre/ej$a;", "graphicFrag", "s0", "(Lre/ej$a;Landroidx/compose/runtime/a;I)V", "Lge/i4;", "iconRating", "x0", "(Lge/i4;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lre/oi;", "frag", "E0", "(Lre/oi;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Loy/v8;", "H0", "(Loy/v8;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lre/di;", "title", "Landroidx/compose/ui/Modifier;", "modifier", "columnIndex", "startIndex", "mediaOverlay", "L0", "(Lre/di;Ljava/lang/String;Landroidx/compose/ui/Modifier;IIFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Loy/u6;", "A0", "(Loy/u6;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lge/r7;", "badge", "p0", "(Lge/r7;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Loy/u6$b;", "phrase", "Y0", "(Loy/u6$b;Landroidx/compose/runtime/a;I)V", "Loy/v8$d;", "displayMessages", "r1", "(Ljava/util/List;)Ljava/lang/String;", "", "w1", "(Ljd3/j;)Z", "combineNextRow", "Ljd3/a;", "s1", "(ZLandroidx/compose/runtime/a;I)Ljd3/a;", "Landroidx/compose/foundation/layout/f1;", "t1", "(ZLandroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "Loy/g2$g;", "phrasePart", "x1", "(Ljava/util/List;)Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Map;", "b", "Lyq2/d;", "e", "d", "viewHeight", "viewWidth", "carouselWidth", "carouselHeight", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tq2.q0 */
/* loaded from: classes2.dex */
public final class C74002q0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, e02> rowThemeMap;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C85950d compareTableViewModel;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CompareTableCell.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Ltq2/q0$a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tq2.q0$a */
    public static final class a {

        /* renamed from: e */
        public static final a f298948e = new a("LodgingCompareTextItems", 0, "LodgingCompareTextItems");

        /* renamed from: f */
        public static final a f298949f = new a("LodgingCardPhrase", 1, "LodgingCardPhrase");

        /* renamed from: g */
        public static final a f298950g = new a("EGDSIconRating", 2, "EGDSIconRating");

        /* renamed from: h */
        public static final a f298951h = new a("EGDSStandardBadge", 3, "EGDSStandardBadge");

        /* renamed from: i */
        public static final a f298952i = new a("LodgingCardPriceSection", 4, "LodgingCardPriceSection");

        /* renamed from: j */
        public static final a f298953j = new a("LodgingCardRating", 5, "LodgingCardRating");

        /* renamed from: k */
        public static final /* synthetic */ a[] f298954k;

        /* renamed from: l */
        public static final /* synthetic */ EnumEntries f298955l;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String value;

        static {
            a[] aVarArrM233368a = m233368a();
            f298954k = aVarArrM233368a;
            f298955l = EnumEntriesKt.m123683a(aVarArrM233368a);
        }

        public a(String str, int i14, String str2) {
            this.value = str2;
        }

        /* renamed from: a */
        public static final /* synthetic */ a[] m233368a() {
            return new a[]{f298948e, f298949f, f298950g, f298951h, f298952i, f298953j};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f298954k.clone();
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    /* compiled from: CompareTableCell.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tq2.q0$b */
    public static final class b implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ComparePhraseFragment.PhrasePart> f298957d;

        /* renamed from: e */
        public final /* synthetic */ C74002q0 f298958e;

        public b(List<ComparePhraseFragment.PhrasePart> list, C74002q0 c74002q0) {
            this.f298957d = list;
            this.f298958e = c74002q0;
        }

        /* renamed from: a */
        public final void m233370a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            String text;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(634225584, i14, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableCell.RenderPhrase.<anonymous>.<anonymous> (CompareTableCell.kt:536)");
            }
            List<ComparePhraseFragment.PhrasePart> list = this.f298957d;
            C74002q0 c74002q0 = this.f298958e;
            String str = null;
            for (ComparePhraseFragment.PhrasePart phrasePart : list) {
                c74002q0.m233350W0(phrasePart.getEgdsStylizedText(), interfaceC3048a, 0);
                EgdsStylizedText egdsStylizedText = phrasePart.getEgdsStylizedText();
                String str2 = (egdsStylizedText == null || (text = egdsStylizedText.getText()) == null) ? str : text;
                ComparePhraseFragment.OnShoppingActionableIcon onShoppingActionableIcon = phrasePart.getOnShoppingActionableIcon();
                interfaceC3048a.mo12271u(-2001545125);
                if (onShoppingActionableIcon == null) {
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    interfaceC3048a2 = interfaceC3048a;
                    c74002q0.m233357l0(onShoppingActionableIcon.getIcon().getIcon(), onShoppingActionableIcon.getActionId(), str2, interfaceC3048a2, 0);
                }
                interfaceC3048a2.mo12262r();
                str = str2;
                interfaceC3048a = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m233370a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CompareTableCell.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tq2.q0$c */
    public static final class c implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingGalleryCarousel f298959d;

        /* renamed from: e */
        public final /* synthetic */ C62959d f298960e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f298961f;

        /* renamed from: g */
        public final /* synthetic */ C74002q0 f298962g;

        /* renamed from: h */
        public final /* synthetic */ String f298963h;

        /* renamed from: i */
        public final /* synthetic */ int f298964i;

        public c(LodgingGalleryCarousel lodgingGalleryCarousel, C62959d c62959d, InterfaceC74590v interfaceC74590v, C74002q0 c74002q0, String str, int i14) {
            this.f298959d = lodgingGalleryCarousel;
            this.f298960e = c62959d;
            this.f298961f = interfaceC74590v;
            this.f298962g = c74002q0;
            this.f298963h = str;
            this.f298964i = i14;
        }

        /* renamed from: h */
        public static final Unit m233372h(C62959d c62959d, InterfaceC74590v interfaceC74590v, C74002q0 c74002q0, String str, int i14) {
            if (c62959d != null) {
                C76241a.m238850d(interfaceC74590v, null, null, null, null, null, 31, null);
                c74002q0.compareTableViewModel.m269892T3(str, i14);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m233373g(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            String strM120541e;
            String strM120543g;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i16 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-421264499, i16, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableCell.RenderPropertyGallery.<anonymous>.<anonymous>.<anonymous> (CompareTableCell.kt:664)");
            }
            LodgingMediaItem.OnImage onImage = this.f298959d.m184238f().get(i14).getLodgingMediaItem().getMedia().getOnImage();
            Image image = onImage != null ? onImage.getImage() : null;
            final C62959d c62959d = this.f298960e;
            final InterfaceC74590v interfaceC74590v = this.f298961f;
            final C74002q0 c74002q0 = this.f298962g;
            final String str = this.f298963h;
            final int i17 = this.f298964i;
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            Modifier modifierMo7548c = C2044s.f10280a.mo7548c(companion, companion2.m12804g());
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote((image == null || (strM120543g = image.m120543g()) == null) ? "" : strM120543g, false, null, false, 14, null);
            EnumC62199a enumC62199a = EnumC62199a.f247569f;
            if (image == null || (strM120541e = image.m120541e()) == null) {
                strM120541e = "";
            }
            interfaceC3048a.mo12271u(1038591097);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c62959d) | interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12203Q(c74002q0) | interfaceC3048a.mo12268t(str) | interfaceC3048a.mo12283y(i17);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Object obj = new Function0() { // from class: tq2.r0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C74002q0.c.m233372h(c62959d, interfaceC74590v, c74002q0, str, i17);
                    }
                };
                interfaceC3048a.mo12187I(obj);
                objMo12199O = obj;
            }
            interfaceC3048a.mo12262r();
            C18399a0.m45666b(remote, modifierMo7548c, strM120541e, null, enumC62199a, null, null, 0, false, (Function0) objMo12199O, null, null, null, interfaceC3048a, 24576, 0, 7656);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m233373g(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CompareTableCell.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Ltq2/q0$d;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", PhoneLaunchActivity.TAG, "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tq2.q0$d */
    public static final class d {

        /* renamed from: e */
        public static final d f298965e = new d("PRIMARY", 0, 0);

        /* renamed from: f */
        public static final d f298966f = new d("TERTIARY", 1, 5);

        /* renamed from: g */
        public static final /* synthetic */ d[] f298967g;

        /* renamed from: h */
        public static final /* synthetic */ EnumEntries f298968h;

        /* renamed from: d, reason: from kotlin metadata */
        public final int value;

        static {
            d[] dVarArrM233374a = m233374a();
            f298967g = dVarArrM233374a;
            f298968h = EnumEntriesKt.m123683a(dVarArrM233374a);
        }

        public d(String str, int i14, int i15) {
            this.value = i15;
        }

        /* renamed from: a */
        public static final /* synthetic */ d[] m233374a() {
            return new d[]{f298965e, f298966f};
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) f298967g.clone();
        }

        /* renamed from: b, reason: from getter */
        public final int getValue() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CompareTableCell.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Ltq2/q0$e;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tq2.q0$e */
    public static final class e {

        /* renamed from: e */
        public static final e f298970e = new e("Icon", 0, "Icon");

        /* renamed from: f */
        public static final /* synthetic */ e[] f298971f;

        /* renamed from: g */
        public static final /* synthetic */ EnumEntries f298972g;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String value;

        static {
            e[] eVarArrM233376a = m233376a();
            f298971f = eVarArrM233376a;
            f298972g = EnumEntriesKt.m123683a(eVarArrM233376a);
        }

        public e(String str, int i14, String str2) {
            this.value = str2;
        }

        /* renamed from: a */
        public static final /* synthetic */ e[] m233376a() {
            return new e[]{f298970e};
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) f298971f.clone();
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    /* compiled from: CompareTableCell.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tq2.q0$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTableDataItem f298974d;

        /* renamed from: e */
        public final /* synthetic */ C74002q0 f298975e;

        /* renamed from: f */
        public final /* synthetic */ float f298976f;

        /* renamed from: g */
        public final /* synthetic */ Function4<InterfaceC2021k, Object, InterfaceC3048a, Integer, Unit> f298977g;

        /* compiled from: CompareTableCell.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: tq2.q0$f$a */
        public static final class a implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function4<InterfaceC2021k, Object, InterfaceC3048a, Integer, Unit> f298978d;

            /* renamed from: e */
            public final /* synthetic */ Object f298979e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function4<? super InterfaceC2021k, Object, ? super InterfaceC3048a, ? super Integer, Unit> function4, Object obj) {
                this.f298978d = function4;
                this.f298979e = obj;
            }

            /* renamed from: a */
            public final void m233379a(InterfaceC2021k RenderPropertyGallery, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(RenderPropertyGallery, "$this$RenderPropertyGallery");
                if ((i14 & 6) == 0) {
                    i14 |= interfaceC3048a.mo12268t(RenderPropertyGallery) ? 4 : 2;
                }
                if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-2123196076, i14, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableCell.getCompareTableCell.<anonymous>.<anonymous>.<anonymous> (CompareTableCell.kt:168)");
                }
                Function4<InterfaceC2021k, Object, InterfaceC3048a, Integer, Unit> function4 = this.f298978d;
                if (function4 != null) {
                    function4.invoke(RenderPropertyGallery, this.f298979e, interfaceC3048a, Integer.valueOf(i14 & 14));
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) {
                m233379a(interfaceC2021k, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f(EGDSTableDataItem eGDSTableDataItem, C74002q0 c74002q0, float f14, Function4<? super InterfaceC2021k, Object, ? super InterfaceC3048a, ? super Integer, Unit> function4) {
            this.f298974d = eGDSTableDataItem;
            this.f298975e = c74002q0;
            this.f298976f = f14;
            this.f298977g = function4;
        }

        /* renamed from: a */
        public final void m233378a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1770952887, i14, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableCell.getCompareTableCell.<anonymous>.<anonymous> (CompareTableCell.kt:118)");
            }
            Object value = this.f298974d.getValue();
            if (value instanceof TableHeaderDataSource) {
                interfaceC3048a.mo12271u(-407181569);
                boolean zM233365w1 = this.f298975e.m233365w1(this.f298974d);
                CellBorder cellBorderM233361s1 = this.f298975e.m233361s1(zM233365w1, interfaceC3048a, 0);
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7347j(C0438i.m1314n(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, cellBorderM233361s1, 5, null), this.f298975e.m233362t1(zM233365w1, interfaceC3048a, 0)), "Merged Title Rating Cell");
                C74002q0 c74002q0 = this.f298975e;
                EGDSTableDataItem eGDSTableDataItem = this.f298974d;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                c74002q0.m233355d1((TableHeaderDataSource) value, eGDSTableDataItem.getTitle(), interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            } else if (value instanceof CompareCellContentFragment) {
                interfaceC3048a.mo12271u(-406411064);
                boolean zM233365w12 = this.f298975e.m233365w1(this.f298974d);
                CellBorder cellBorderM233361s12 = this.f298975e.m233361s1(zM233365w12, interfaceC3048a, 0);
                Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7347j(C0438i.m1314n(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, cellBorderM233361s12, 5, null), this.f298975e.m233362t1(zM233365w12, interfaceC3048a, 0)), "Compare Cell Content");
                C74002q0 c74002q02 = this.f298975e;
                EGDSTableDataItem eGDSTableDataItem2 = this.f298974d;
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM15206a2);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2024l c2024l2 = C2024l.f10204a;
                c74002q02.m233356j0((CompareCellContentFragment) value, eGDSTableDataItem2.getTitle(), interfaceC3048a, 0, 0);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            } else if (value instanceof CompareViewRowFragment) {
                interfaceC3048a.mo12271u(-405552488);
                this.f298975e.m233353Z((CompareViewRowFragment) value, this.f298974d.m109173a().getColumnIndex(), interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else if (value instanceof CompareRemoveRowFragment) {
                interfaceC3048a.mo12271u(-405383786);
                this.f298975e.m233349T((CompareRemoveRowFragment) value, this.f298974d.m109173a().getColumnIndex(), interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else if (value instanceof CompareMediaRowFragment) {
                interfaceC3048a.mo12271u(-405203118);
                String title = this.f298974d.getTitle();
                int columnIndex = this.f298974d.m109173a().getColumnIndex();
                this.f298975e.m233347L0((CompareMediaRowFragment) value, title, null, columnIndex, 0, this.f298976f, C76975c.m241308e(-2123196076, true, new a(this.f298977g, value), interfaceC3048a, 54), interfaceC3048a, 1572864, 20);
                interfaceC3048a.mo12262r();
            } else if (value instanceof C78248j) {
                interfaceC3048a.mo12271u(-404693044);
                this.f298975e.m233354b1((C78248j) value, this.f298974d.getTitle(), this.f298974d.m109173a().getColumnIndex(), this.f298974d, interfaceC3048a, EGDSTableDataItem.f140121e << 9);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-404551219);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233378a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C74002q0(@NotNull Map<Integer, ? extends e02> rowThemeMap, @NotNull C85950d compareTableViewModel) {
        Intrinsics.checkNotNullParameter(rowThemeMap, "rowThemeMap");
        Intrinsics.checkNotNullParameter(compareTableViewModel, "compareTableViewModel");
        this.rowThemeMap = rowThemeMap;
        this.compareTableViewModel = compareTableViewModel;
    }

    /* renamed from: B0 */
    public static final Unit m233242B0(String str, EgdsStandardBadge egdsStandardBadge, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str + " " + egdsStandardBadge.getAccessibility());
        C77035t.m241666u0(clearAndSetSemantics, "EGDSStandardBadge");
        return Unit.f159932a;
    }

    /* renamed from: C0 */
    public static final Unit m233244C0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: D0 */
    public static final Unit m233246D0(C74002q0 c74002q0, LodgingCardRating lodgingCardRating, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        c74002q0.m233344A0(lodgingCardRating, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F0 */
    public static final Unit m233249F0(String str, ComparePhraseFragment comparePhraseFragment, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str + " " + comparePhraseFragment.getAccessibilityLabel());
        return Unit.f159932a;
    }

    /* renamed from: G0 */
    public static final Unit m233251G0(C74002q0 c74002q0, ComparePhraseFragment comparePhraseFragment, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        c74002q0.m233345E0(comparePhraseFragment, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I0 */
    public static final Unit m233254I0(String str, String str2, String str3, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str + " " + str2 + "  " + str3);
        return Unit.f159932a;
    }

    /* renamed from: J0 */
    public static final Unit m233256J0(AbstractC9428u1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: K0 */
    public static final Unit m233258K0(C74002q0 c74002q0, LodgingPriceSection lodgingPriceSection, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        c74002q0.m233346H0(lodgingPriceSection, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: M0 */
    public static final int m233261M0(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: N0 */
    public static final void m233263N0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: O0 */
    public static final int m233265O0(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: P0 */
    public static final void m233267P0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: Q0 */
    public static final Unit m233268Q0(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m233267P0(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m233263N0(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m233269R(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        if (str == null) {
            str = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, str);
        return Unit.f159932a;
    }

    /* renamed from: R0 */
    public static final Unit m233270R0(C74002q0 c74002q0, int i14) {
        c74002q0.compareTableViewModel.m269879G3(i14);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m233271S(C74002q0 c74002q0, String str, String str2, int i14, Function0 function0, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        c74002q0.m233348Q(str, str2, i14, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S0 */
    public static final int m233272S0(LodgingGalleryCarousel lodgingGalleryCarousel) {
        return lodgingGalleryCarousel.m184238f().size();
    }

    /* renamed from: T0 */
    public static final Unit m233273T0(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m233274U(C74002q0 c74002q0, int i14, CompareRemoveRowFragment compareRemoveRowFragment) {
        c74002q0.compareTableViewModel.m269883K3(i14, compareRemoveRowFragment);
        return Unit.f159932a;
    }

    /* renamed from: U0 */
    public static final Unit m233275U0(InterfaceC74590v interfaceC74590v, C74002q0 c74002q0, String str, int i14) {
        C76241a.m238850d(interfaceC74590v, null, null, null, null, null, 31, null);
        c74002q0.compareTableViewModel.m269892T3(str, i14);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m233276V(C74002q0 c74002q0, int i14, CompareRemoveRowFragment compareRemoveRowFragment) {
        c74002q0.compareTableViewModel.m269883K3(i14, compareRemoveRowFragment);
        return Unit.f159932a;
    }

    /* renamed from: V0 */
    public static final Unit m233277V0(C74002q0 c74002q0, CompareMediaRowFragment compareMediaRowFragment, String str, Modifier modifier, int i14, int i15, float f14, Function3 function3, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        c74002q0.m233347L0(compareMediaRowFragment, str, modifier, i14, i15, f14, function3, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m233278W(C74002q0 c74002q0, CompareRemoveRowFragment compareRemoveRowFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        c74002q0.m233349T(compareRemoveRowFragment, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: X0 */
    public static final Unit m233279X0(C74002q0 c74002q0, EgdsStylizedText egdsStylizedText, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c74002q0.m233350W0(egdsStylizedText, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m233280Y(C74002q0 c74002q0, CompareTextItemsFragment compareTextItemsFragment, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        c74002q0.m233351X(compareTextItemsFragment, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Z0 */
    public static final Unit m233281Z0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final int m233283a0(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: a1 */
    public static final Unit m233284a1(C74002q0 c74002q0, LodgingCardRating.Phrase phrase, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c74002q0.m233352Y0(phrase, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final void m233286b0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: c0 */
    public static final int m233288c0(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: c1 */
    public static final Unit m233289c1(C74002q0 c74002q0, C78248j c78248j, String str, int i14, EGDSTableDataItem eGDSTableDataItem, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        c74002q0.m233354b1(c78248j, str, i14, eGDSTableDataItem, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final void m233291d0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: e0 */
    public static final Unit m233293e0(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m233286b0(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m233291d0(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: e1 */
    public static final Unit m233294e1(C74002q0 c74002q0, TableHeaderDataSource tableHeaderDataSource, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c74002q0.m233355d1(tableHeaderDataSource, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m233296f0(C74002q0 c74002q0) {
        c74002q0.compareTableViewModel.m269881I3();
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m233299g0(C74002q0 c74002q0, Context context, CompareViewRowFragment compareViewRowFragment, int i14) {
        c74002q0.compareTableViewModel.m269893U3(context, compareViewRowFragment, i14);
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m233302h0(C74002q0 c74002q0, Context context, CompareViewRowFragment compareViewRowFragment, int i14) {
        c74002q0.compareTableViewModel.m269893U3(context, compareViewRowFragment, i14);
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m233305i0(C74002q0 c74002q0, CompareViewRowFragment compareViewRowFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        c74002q0.m233353Z(compareViewRowFragment, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m233310k0(C74002q0 c74002q0, CompareCellContentFragment compareCellContentFragment, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        c74002q0.m233356j0(compareCellContentFragment, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m233315m0(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = "";
        }
        C77035t.m241632d0(semantics, str);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final Unit m233318n0(C74002q0 c74002q0, String str) {
        c74002q0.compareTableViewModel.m269887O3(str);
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final Unit m233321o0(C74002q0 c74002q0, Icon icon, String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c74002q0.m233357l0(icon, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final Unit m233326q0(String str, String str2, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str + " " + str2);
        C77035t.m241666u0(clearAndSetSemantics, "EGDSStandardBadge");
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final Unit m233329r0(C74002q0 c74002q0, EgdsStandardBadge egdsStandardBadge, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        c74002q0.m233358p0(egdsStandardBadge, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t0 */
    public static final Unit m233332t0(C74002q0 c74002q0, CompareTextItemsFragment.Graphic graphic, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c74002q0.m233360s0(graphic, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final Unit m233335v0(String str, String str2, String str3, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str + " " + str2 + " " + str3);
        return Unit.f159932a;
    }

    /* renamed from: v1 */
    public static final Function2 m233336v1(C74002q0 c74002q0, float f14, Function4 function4, EGDSTableDataItem dataItem) {
        Intrinsics.checkNotNullParameter(dataItem, "dataItem");
        return C76975c.m241306c(1770952887, true, new f(dataItem, c74002q0, f14, function4));
    }

    /* renamed from: w0 */
    public static final Unit m233338w0(C74002q0 c74002q0, List list, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        c74002q0.m233363u0(list, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y0 */
    public static final Unit m233341y0(String str, EgdsIconRating egdsIconRating, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibility = egdsIconRating != null ? egdsIconRating.getAccessibility() : null;
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, str + " " + accessibility);
        return Unit.f159932a;
    }

    /* renamed from: z0 */
    public static final Unit m233343z0(C74002q0 c74002q0, EgdsIconRating egdsIconRating, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        c74002q0.m233366x0(egdsIconRating, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* renamed from: A0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m233344A0(final p497oy.LodgingCardRating r20, java.lang.String r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tq2.C74002q0.m233344A0(oy.u6, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* renamed from: E0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m233345E0(final re.ComparePhraseFragment r24, java.lang.String r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tq2.C74002q0.m233345E0(re.oi, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0186  */
    /* renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m233346H0(final p497oy.LodgingPriceSection r26, java.lang.String r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tq2.C74002q0.m233346H0(oy.v8, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010d  */
    /* renamed from: L0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m233347L0(final re.CompareMediaRowFragment r51, final java.lang.String r52, androidx.compose.p019ui.Modifier r53, final int r54, int r55, final float r56, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r57, androidx.compose.runtime.InterfaceC3048a r58, final int r59, final int r60) {
        /*
            Method dump skipped, instructions count: 1210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tq2.C74002q0.m233347L0(re.di, java.lang.String, androidx.compose.ui.Modifier, int, int, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Q */
    public final void m233348Q(final String str, final String str2, final int i14, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-764724987);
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
        if ((i15 & 3072) == 0) {
            function02 = function0;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        } else {
            function02 = function0;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-764724987, i16, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableCell.CompareCellButton (CompareTableCell.kt:329)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            float fM48422n6 = c18518c.m48422n6(interfaceC3048aMo12172C, i17);
            C18516a c18516a = C18516a.f60310a;
            int i18 = C18516a.f60311b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7349l(C2043r1.m7571f(C0438i.m1314n(companion, null, new CellBorder(fM48422n6, c18516a.m47809oo(interfaceC3048aMo12172C, i18), null), null, new CellBorder(c18518c.m48422n6(interfaceC3048aMo12172C, i17), c18516a.m47809oo(interfaceC3048aMo12172C, i18), null), 5, null), 0.0f, 1, null), c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48112A5(interfaceC3048aMo12172C, i17)), "Property Button");
            interfaceC3048aMo12172C.mo12271u(1875732200);
            boolean z14 = (i16 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: tq2.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C74002q0.m233269R(str2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O);
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            int i19 = ((i16 >> 6) & 112) | 3072;
            int i24 = i16 << 12;
            EGDSButtonKt.m45618g(AbstractC82441k.Companion.m260426b(AbstractC82441k.INSTANCE, i14, null, null, 6, null), function02, C2043r1.m7573h(C2044s.f10280a.mo7548c(companion, companion2.m12804g()), 0.0f, 1, null), AbstractC82436f.d.f340245d, str, str2, false, false, false, null, interfaceC3048aMo12172C, i19 | (57344 & i24) | (i24 & 458752), 960);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tq2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74002q0.m233271S(this.f298980d, str, str2, i14, function0, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public final void m233349T(final CompareRemoveRowFragment compareRemoveRowFragment, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        UITertiaryButton.Icon icon;
        Icon icon2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-77279290);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(compareRemoveRowFragment) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-77279290, i16, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableCell.CompareRemoveButton (CompareTableCell.kt:290)");
            }
            CompareRemoveRowFragment.Action action = compareRemoveRowFragment.getAction();
            UITertiaryButton uITertiaryButton = action != null ? action.getUITertiaryButton() : null;
            if (this.compareTableViewModel.m269877E3()) {
                interfaceC3048aMo12172C.mo12271u(-849524358);
                AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340253g);
                String token = (uITertiaryButton == null || (icon = uITertiaryButton.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
                interfaceC3048aMo12172C.mo12271u(-443039798);
                Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12262r();
                AbstractC82436f.IconOnly iconOnly = new AbstractC82436f.IconOnly(numM195972m != null ? numM195972m.intValue() : C18376R.drawable.icon__close, uITertiaryButton != null ? uITertiaryButton.getAccessibility() : null);
                String accessibility = uITertiaryButton != null ? uITertiaryButton.getAccessibility() : null;
                interfaceC3048aMo12172C.mo12271u(-443032609);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this) | ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(compareRemoveRowFragment);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: tq2.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C74002q0.m233274U(this.f298851d, i14, compareRemoveRowFragment);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45618g(secondary, (Function0) objMo12199O, null, iconOnly, null, accessibility, false, false, false, null, interfaceC3048aMo12172C, 6, 980);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-848899956);
                String primary = uITertiaryButton != null ? uITertiaryButton.getPrimary() : null;
                String accessibility2 = uITertiaryButton != null ? uITertiaryButton.getAccessibility() : null;
                int value = d.f298966f.getValue();
                interfaceC3048aMo12172C.mo12271u(-443018901);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this) | ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(compareRemoveRowFragment);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: tq2.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C74002q0.m233276V(this.f298860d, i14, compareRemoveRowFragment);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m233348Q(primary, accessibility2, value, (Function0) objMo12199O2, interfaceC3048aMo12172C, ((i16 << 6) & 57344) | 384);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tq2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74002q0.m233278W(this.f298870d, compareRemoveRowFragment, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: W0 */
    public final void m233350W0(final EgdsStylizedText egdsStylizedText, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-524327904);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsStylizedText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-524327904, i15, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableCell.RenderText (CompareTableCell.kt:455)");
            }
            if (egdsStylizedText != null) {
                C18465v0.m46468a(egdsStylizedText.getText(), C62919e0.m195863j(egdsStylizedText, null, 0, 3, null), C3519q2.m15206a(Modifier.INSTANCE, "Compare Text Item"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 384, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tq2.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74002q0.m233279X0(this.f298874d, egdsStylizedText, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public final void m233351X(final CompareTextItemsFragment compareTextItemsFragment, String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        C74002q0 c74002q0;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1151074261);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(compareTextItemsFragment) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c74002q0 = this;
            str2 = str;
        } else {
            if (i17 != 0) {
                str = "";
            }
            String str3 = str;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1151074261, i16, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableCell.CompareTextItem (CompareTableCell.kt:411)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            List<CompareTextItemsFragment.Item> listM200150a = compareTextItemsFragment != null ? compareTextItemsFragment.m200150a() : null;
            interfaceC3048aMo12172C.mo12271u(1686986189);
            if (listM200150a == null) {
                c74002q0 = this;
            } else {
                c74002q0 = this;
                c74002q0.m233363u0(listM200150a, str3, interfaceC3048aMo12172C, i16 & 1008, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            str2 = str3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final C74002q0 c74002q02 = c74002q0;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tq2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74002q0.m233280Y(this.f299023d, compareTextItemsFragment, str2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* renamed from: Y0 */
    public final void m233352Y0(final LodgingCardRating.Phrase phrase, InterfaceC3048a interfaceC3048a, final int i14) {
        String str;
        int i15;
        boolean z14;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1885851385);
        int i17 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(phrase) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i17 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1885851385, i17, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableCell.RenderTextAndActionableIcon (CompareTableCell.kt:774)");
            }
            ?? r14 = 0;
            EnumC43634c enumC43634cM137068a = C43635d.m137068a(interfaceC3048aMo12172C, 0);
            int i18 = 1;
            boolean z15 = (enumC43634cM137068a == EnumC43634c.f174739e || enumC43634cM137068a == EnumC43634c.f174738d) ? false : true;
            for (LodgingCardGuestRating.PhrasePart phrasePart : m233367x1(phrase.getLodgingCardGuestRating().m183358b())) {
                Modifier modifierM7538e = Modifier.INSTANCE;
                Modifier modifierM7573h = C2043r1.m7573h(modifierM7538e, 0.0f, i18, null);
                interfaceC3048aMo12172C.mo12271u(-1330434879);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: tq2.a0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C74002q0.m233281Z0((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241497e = C77028m.m241497e(modifierM7573h, r14, (Function1) objMo12199O);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, r14);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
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
                EgdsStylizedTextFragment egdsStylizedTextFragment = phrasePart.getEgdsStylizedTextFragment();
                interfaceC3048aMo12172C.mo12271u(223019595);
                if (egdsStylizedTextFragment == null) {
                    str = null;
                } else {
                    if (!z15) {
                        modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, modifierM7538e, 1.0f, false, 2, null);
                    }
                    Modifier modifier = modifierM7538e;
                    EgdsStylizedText egdsStylizedTextM195858e = C62919e0.m195858e(egdsStylizedTextFragment);
                    str = null;
                    C62919e0.m195855b(modifier, egdsStylizedTextM195858e, 0, 3, 0, interfaceC3048aMo12172C, 3072, 20);
                }
                interfaceC3048aMo12172C.mo12262r();
                LodgingCardGuestRating.OnShoppingActionableIcon onShoppingActionableIcon = phrasePart.getOnShoppingActionableIcon();
                interfaceC3048aMo12172C.mo12271u(223030171);
                if (onShoppingActionableIcon == null) {
                    i16 = i17;
                    i15 = i18;
                    z14 = false;
                } else {
                    Icon icon = onShoppingActionableIcon.getIcon().getIcon();
                    String actionId = onShoppingActionableIcon.getActionId();
                    EgdsStylizedTextFragment egdsStylizedTextFragment2 = phrasePart.getEgdsStylizedTextFragment();
                    i15 = i18;
                    z14 = false;
                    i16 = i17;
                    m233357l0(icon, actionId, egdsStylizedTextFragment2 != null ? egdsStylizedTextFragment2.getText() : str, interfaceC3048aMo12172C, (i17 << 6) & 7168);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                i17 = i16;
                i18 = i15;
                r14 = z14;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tq2.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74002q0.m233284a1(this.f298797d, phrase, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z */
    public final void m233353Z(final CompareViewRowFragment compareViewRowFragment, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(525707972);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(compareViewRowFragment) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(525707972, i16, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableCell.CompareViewButton (CompareTableCell.kt:231)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(108791411);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(108793299);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "CompareViewButton");
            interfaceC3048aMo12172C.mo12271u(108799350);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: tq2.k0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C74002q0.m233293e0(interfaceC53434f1, interfaceC53434f12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM15206a, (Function1) objMo12199O3);
            ComposableSize composableSize = new ComposableSize(m233283a0(interfaceC53434f1), m233288c0(interfaceC53434f12));
            String strM269904a = C85950d.INSTANCE.m269904a();
            interfaceC3048aMo12172C.mo12271u(108819496);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: tq2.l0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C74002q0.m233296f0(this.f298905d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, strM269904a, composableSize, false, true, false, null, (Function0) objMo12199O4, 32, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM245735z);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            if (this.compareTableViewModel.m269877E3()) {
                interfaceC3048aMo12172C.mo12271u(-13947340);
                Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
                AbstractC82441k abstractC82441kM260426b = AbstractC82441k.Companion.m260426b(AbstractC82441k.INSTANCE, d.f298965e.getValue(), null, null, 6, null);
                AbstractC82436f.d dVar = AbstractC82436f.d.f340245d;
                String primary = compareViewRowFragment.getPrimary();
                String accessibility = compareViewRowFragment.getAccessibility();
                interfaceC3048aMo12172C.mo12271u(276655971);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(compareViewRowFragment) | ((i16 & 112) == 32);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: tq2.m0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C74002q0.m233299g0(this.f298910d, context, compareViewRowFragment, i14);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45618g(abstractC82441kM260426b, (Function0) objMo12199O5, modifierM7573h, dVar, primary, accessibility, false, false, false, null, interfaceC3048aMo12172C, 3456, 960);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-13314816);
                String primary2 = compareViewRowFragment.getPrimary();
                int i17 = i16;
                String accessibility2 = compareViewRowFragment.getAccessibility();
                int value = d.f298965e.getValue();
                interfaceC3048aMo12172C.mo12271u(276672363);
                boolean zMo12203Q3 = ((i17 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(compareViewRowFragment);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function0() { // from class: tq2.n0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C74002q0.m233302h0(this.f298923d, context, compareViewRowFragment, i14);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                m233348Q(primary2, accessibility2, value, (Function0) objMo12199O6, interfaceC3048aMo12172C, (57344 & (i17 << 6)) | 384);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tq2.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74002q0.m233305i0(this.f298933d, compareViewRowFragment, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: b1 */
    public final void m233354b1(final C78248j c78248j, final String str, final int i14, final EGDSTableDataItem eGDSTableDataItem, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1627309932);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(c78248j) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            str2 = str;
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= (i15 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(eGDSTableDataItem) : interfaceC3048aMo12172C.mo12203Q(eGDSTableDataItem) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(this) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i17 = i16;
        if ((i17 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1627309932, i17, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableCell.TableFooter (CompareTableCell.kt:195)");
            }
            boolean zM233365w1 = m233365w1(eGDSTableDataItem);
            int i18 = (i17 >> 9) & 112;
            CellBorder cellBorderM233361s1 = m233361s1(zM233365w1, interfaceC3048aMo12172C, i18);
            InterfaceC2006f1 interfaceC2006f1M233362t1 = m233362t1(zM233365w1, interfaceC3048aMo12172C, i18);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7347j(C0438i.m1314n(C2043r1.m7571f(companion, 0.0f, 1, null), null, null, null, cellBorderM233361s1, 5, null), interfaceC2006f1M233362t1), "Merged Price View Remove Cell");
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i19 = (i17 >> 6) & 896;
            m233346H0(c78248j.getPriceSection(), str2, interfaceC3048aMo12172C, (i17 & 112) | i19, 0);
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i24), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i24), 5, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7421b(), companion2.m12806i(), interfaceC3048aMo12172C, 54);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7352o2 = C1998d1.m7352o(InterfaceC2035o1.m7538e(c2038p1, companion, 4.0f, false, 2, null), 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i24), 0.0f, 11, null);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o2);
            Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a4);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
            int i25 = ((i17 >> 3) & 112) | i19;
            m233353Z(c78248j.getViewButton(), i14, interfaceC3048aMo12172C, i25);
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM7352o3 = C1998d1.m7352o(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), c18518c.m48517z5(interfaceC3048aMo12172C, i24), 0.0f, 0.0f, 0.0f, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7207h3 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a5 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o3);
            Function0<InterfaceC3377c> function0M14357a5 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a5);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7207h3, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion3.m14358b();
            if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
            }
            C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion3.m14362f());
            m233349T(c78248j.getRemoveButton(), i14, interfaceC3048aMo12172C, i25);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tq2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74002q0.m233289c1(this.f299042d, c78248j, str, i14, eGDSTableDataItem, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d1 */
    public final void m233355d1(final TableHeaderDataSource tableHeaderDataSource, String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C74002q0 c74002q0;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-736471649);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tableHeaderDataSource) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c74002q0 = this;
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-736471649, i15, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableCell.TableHeader (CompareTableCell.kt:182)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i16 = i15 & 1008;
            c74002q0 = this;
            str2 = str;
            c74002q0.m233351X(tableHeaderDataSource.getTitle(), str2, interfaceC3048aMo12172C, i16, 0);
            c74002q0.m233366x0(tableHeaderDataSource.getRating(), str2, interfaceC3048aMo12172C, i16, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tq2.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74002q0.m233294e1(this.f298863d, tableHeaderDataSource, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j0 */
    public final void m233356j0(final CompareCellContentFragment compareCellContentFragment, String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        C74002q0 c74002q0;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1799015344);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(compareCellContentFragment) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c74002q0 = this;
            str2 = str;
        } else {
            if (i17 != 0) {
                str = "";
            }
            String str3 = str;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1799015344, i16, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableCell.ProcessCompareCellFragment (CompareTableCell.kt:366)");
            }
            String str4 = compareCellContentFragment.get__typename();
            if (Intrinsics.m123810e(str4, a.f298948e.getValue())) {
                interfaceC3048aMo12172C.mo12271u(-484841176);
                c74002q0 = this;
                c74002q0.m233351X(compareCellContentFragment.getCompareTextItemsFragment(), str3, interfaceC3048aMo12172C, i16 & 1008, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                c74002q0 = this;
                if (Intrinsics.m123810e(str4, a.f298950g.getValue())) {
                    interfaceC3048aMo12172C.mo12271u(-2145032121);
                    if (!c74002q0.compareTableViewModel.m269877E3()) {
                        c74002q0.m233366x0(compareCellContentFragment.getEgdsIconRating(), str3, interfaceC3048aMo12172C, i16 & 1008, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                } else if (Intrinsics.m123810e(str4, a.f298951h.getValue())) {
                    interfaceC3048aMo12172C.mo12271u(-2144778820);
                    c74002q0.m233358p0(compareCellContentFragment.getEgdsStandardBadge(), str3, interfaceC3048aMo12172C, i16 & 1008, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (Intrinsics.m123810e(str4, a.f298953j.getValue())) {
                    interfaceC3048aMo12172C.mo12271u(-2144607235);
                    c74002q0.m233344A0(compareCellContentFragment.getLodgingCardRating(), str3, interfaceC3048aMo12172C, i16 & 1008, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (Intrinsics.m123810e(str4, a.f298949f.getValue())) {
                    interfaceC3048aMo12172C.mo12271u(-2144436828);
                    c74002q0.m233345E0(compareCellContentFragment.getComparePhraseFragment(), str3, interfaceC3048aMo12172C, i16 & 1008, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (Intrinsics.m123810e(str4, a.f298952i.getValue())) {
                    interfaceC3048aMo12172C.mo12271u(-2144264282);
                    if (!c74002q0.compareTableViewModel.m269877E3()) {
                        c74002q0.m233346H0(compareCellContentFragment.getLodgingPriceSection(), str3, interfaceC3048aMo12172C, i16 & 1008, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-2144060240);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            str2 = str3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final C74002q0 c74002q02 = c74002q0;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tq2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74002q0.m233310k0(this.f298900d, compareCellContentFragment, str2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l0 */
    public final void m233357l0(final Icon icon, final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1283062693);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(icon) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1283062693, i15, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableCell.RenderActionableIcon (CompareTableCell.kt:470)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Disclaimer icon");
            interfaceC3048aMo12172C.mo12271u(1294914308);
            boolean z14 = (i15 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: tq2.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C74002q0.m233315m0(str2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            interfaceC3048aMo12172C.mo12271u(1294919103);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this) | ((i15 & 112) == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: tq2.f0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C74002q0.m233318n0(this.f298846d, str);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C62963h.m195963d(C2258n.m8471d(modifierM241498f, false, null, null, (Function0) objMo12199O2, 7, null), C62963h.m195969j(icon, null, null, 3, null), null, null, null, null, interfaceC3048aMo12172C, C62959d.f251130g << 3, 60);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tq2.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74002q0.m233321o0(this.f298854d, icon, str, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* renamed from: p0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m233358p0(final ge.EgdsStandardBadge r16, java.lang.String r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tq2.C74002q0.m233358p0(ge.r7, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r1 */
    public final String m233359r1(List<LodgingPriceSection.DisplayMessage> displayMessages) {
        String value;
        if (displayMessages == null) {
            return "";
        }
        Iterator<T> it = displayMessages.iterator();
        String str = "";
        while (it.hasNext()) {
            List<LodgingPriceSection.LineItem> listM184265a = ((LodgingPriceSection.DisplayMessage) it.next()).m184265a();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM184265a, 10));
            for (LodgingPriceSection.LineItem lineItem : listM184265a) {
                if (Intrinsics.m123810e(lineItem.get__typename(), "LodgingEnrichedMessage")) {
                    LodgingPriceSection.OnLodgingEnrichedMessage onLodgingEnrichedMessage = lineItem.getOnLodgingEnrichedMessage();
                    value = onLodgingEnrichedMessage != null ? onLodgingEnrichedMessage.getValue() : null;
                } else {
                    value = "";
                }
                arrayList.add(value);
            }
            str = ((Object) str) + CollectionsKt.m123302E0(arrayList, ",", null, null, 0, null, null, 62, null) + " ";
        }
        return str;
    }

    /* renamed from: s0 */
    public final void m233360s0(final CompareTextItemsFragment.Graphic graphic, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-434901173);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(graphic) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-434901173, i15, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableCell.RenderGraphic (CompareTableCell.kt:486)");
            }
            CompareTextItemsFragment.Graphic graphic2 = (graphic == null || !Intrinsics.m123810e(graphic.get__typename(), e.f298970e.getValue())) ? null : graphic;
            if (graphic2 != null) {
                UiGraphicFragment.OnIcon onIcon = graphic2.getUiGraphicFragment().getOnIcon();
                IconFragment iconFragment = onIcon != null ? onIcon.getIconFragment() : null;
                interfaceC3048aMo12172C.mo12271u(563430948);
                if (iconFragment != null) {
                    Integer numM195972m = C62963h.m195972m(iconFragment.getToken(), null, interfaceC3048aMo12172C, 0, 1);
                    interfaceC3048aMo12172C.mo12271u(1742488316);
                    if (numM195972m != null) {
                        C18470y.m46503d(numM195972m.intValue(), C68031g.m213507b(iconFragment.getSize()), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), "Compare Icon Item"), iconFragment.getDescription(), C68032h.m213511b(iconFragment.getTheme()).m187179b(interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, 0, 0);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tq2.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74002q0.m233332t0(this.f298881d, graphic, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s1 */
    public final CellBorder m233361s1(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1981939222);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1981939222, i14, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableCell.fetchCellBottom (CompareTableCell.kt:830)");
        }
        CellBorder cellBorder = z14 ? null : new CellBorder(C18518c.f60317a.m48422n6(interfaceC3048a, C18518c.f60318b), C18516a.f60310a.m47809oo(interfaceC3048a, C18516a.f60311b), null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return cellBorder;
    }

    /* renamed from: t1 */
    public final InterfaceC2006f1 m233362t1(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC2006f1 interfaceC2006f1M7338a;
        interfaceC3048a.mo12271u(283453479);
        if (C3049b.m12463J()) {
            C3049b.m12472S(283453479, i14, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableCell.fetchCellPadding (CompareTableCell.kt:842)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(205431658);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            interfaceC2006f1M7338a = C1998d1.m7342e(c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 8, null);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(205617224);
            interfaceC2006f1M7338a = C1998d1.m7338a(C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7338a;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* renamed from: u0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m233363u0(final java.util.List<re.CompareTextItemsFragment.Item> r23, java.lang.String r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tq2.C74002q0.m233363u0(java.util.List, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    @NotNull
    /* renamed from: u1 */
    public final Function1<EGDSTableDataItem, Function2<InterfaceC3048a, Integer, Unit>> m233364u1(final float cellWidth, final Function4<? super InterfaceC2021k, Object, ? super InterfaceC3048a, ? super Integer, Unit> carouselOverlay) {
        return new Function1() { // from class: tq2.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C74002q0.m233336v1(this.f298787d, cellWidth, carouselOverlay, (EGDSTableDataItem) obj);
            }
        };
    }

    /* renamed from: w1 */
    public final boolean m233365w1(EGDSTableDataItem dataItem) {
        return this.rowThemeMap.getOrDefault(Integer.valueOf(dataItem.m109173a().getRowIndex()), e02.f190140i) == e02.f190138g;
    }

    /* renamed from: x0 */
    public final void m233366x0(final EgdsIconRating egdsIconRating, String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(212126255);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(egdsIconRating) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            final String str3 = i17 != 0 ? "" : str;
            if (C3049b.m12463J()) {
                C3049b.m12472S(212126255, i16, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableCell.RenderIconRating (CompareTableCell.kt:505)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Property Rating");
            interfaceC3048aMo12172C.mo12271u(-2106197175);
            boolean zMo12203Q = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(egdsIconRating);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: tq2.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C74002q0.m233341y0(str3, egdsIconRating, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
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
            interfaceC3048aMo12172C.mo12271u(1276788583);
            if (egdsIconRating != null) {
                C18445n0.m46170a((float) egdsIconRating.getRating(), null, false, null, interfaceC3048aMo12172C, 0, 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            str2 = str3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tq2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74002q0.m233343z0(this.f298938d, egdsIconRating, str2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x1 */
    public final List<LodgingCardGuestRating.PhrasePart> m233367x1(List<LodgingCardGuestRating.PhrasePart> phrasePart) {
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        for (Object obj : phrasePart) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            LodgingCardGuestRating.PhrasePart phrasePart2 = (LodgingCardGuestRating.PhrasePart) obj;
            if (phrasePart2.getOnShoppingActionableIcon() != null && i14 > 0) {
                arrayList.add(LodgingCardGuestRating.PhrasePart.m183376b((LodgingCardGuestRating.PhrasePart) arrayList.remove(C41063f.m123529p(arrayList)), null, phrasePart2.getOnShoppingActionableIcon(), null, null, null, null, 61, null));
            } else if (phrasePart2.getOnShoppingActionableIcon() == null) {
                arrayList.add(phrasePart2);
            }
            i14 = i15;
        }
        return arrayList;
    }
}
