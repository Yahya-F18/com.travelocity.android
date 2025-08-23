package so2;

import androidx.view.AbstractC4086d1;
import c10.FlightSearchFormFragment;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionLink;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import ge.CardinalTemplate;
import ge.EgdsBasicLocalizedText;
import ge.EgdsButton;
import ge.EgdsCardinalLocalizedText;
import ge.EgdsLocalizedText;
import io.ably.lib.transport.Defaults;
import j10.EGDSOpenDatePickerActionFragment;
import j10.EgdsSearchFormDatePickerField;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import ke.ClientSideAnalytics;
import ke.ClientSideIncludeUISPrimeAnalytics;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.C73824t;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC73805a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.TypeaheadData;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.C41080w;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import l10.ClientSideImpressionEventAnalyticsFragment;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSSearchFormButtonFragment;
import l10.EGDSSecondaryButtonSwapperFragment;
import l10.EGDSSubmitSearchFormActionFragment;
import l10.EgdsSearchFormInputField;
import l10.SearchToolsEgdsLocalizedText;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightSearchCriteriaInput;
import md0.IdentityInput;
import md0.kl0;
import md0.kr2;
import md0.ud1;
import md0.zl2;
import n10.EgdsSearchFormLocationField;
import n10.OpenTypeaheadActionFragment;
import n10.SearchLocationFragment;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;
import p760y0.SnapshotStateList;
import p760y0.SnapshotStateMap;
import q10.EGDSBasicCheckBoxFragment;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSOpenTravelerSelectorActionFragment;
import q10.EgdsSearchFormTravelersField;
import q10.FlightSearchFormTravelersCompositionFragment;
import q10.SearchFormClientSideAnalyticsFragment;
import qo2.AbstractC62778b;
import qo2.EnumC62792f1;
import qr1.C62959d;
import qr1.C62963h;
import ro2.C65767a;
import ro2.C65772f;
import ro2.C65777k;
import ro2.C65779m;
import ro2.C65781o;
import ro2.EnumC65778l;
import ro2.FlightSRPParams;
import ro2.FullScreenComponentConfig;
import ro2.LegState;
import ro2.SoftPackagesState;
import s00.SearchLocationItemWithLinkFragment;
import s72.C68042r;
import sb3.Option;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import up2.C76130a;
import w12.EnumC78671a;
import wo2.C80115g;
import yp2.C85877f;
import yp2.C85879h;
import yz2.EnumC86408b;
import yz2.SystemEvent;
import z10.SoftPackagesFragment;

/* compiled from: FlightSearchFormViewModel.kt */
@Metadata(m122959d1 = {"\u0000¶\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0011J\u0017\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0011J\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000fH\u0002¢\u0006\u0004\b&\u0010\u0011J\u000f\u0010'\u001a\u00020\u000fH\u0002¢\u0006\u0004\b'\u0010\u0011J\u0019\u0010*\u001a\u0004\u0018\u00010\u000f2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000bH\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J1\u00108\u001a\u00020\u000f2\u0014\b\u0002\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b042\n\b\u0002\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u000201¢\u0006\u0004\b:\u00103J\u0015\u0010;\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b;\u0010<J%\u0010=\u001a\u0002012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u000f¢\u0006\u0004\b?\u0010\u0011J\u0019\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\"0@¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u0004\u0018\u00010C¢\u0006\u0004\bD\u0010EJ!\u0010I\u001a\u00020\u000f2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u000f0F¢\u0006\u0004\bI\u0010JJ!\u0010K\u001a\u00020\u000f2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u000f0F¢\u0006\u0004\bK\u0010JJ!\u0010L\u001a\u00020\u000f2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u000f0F¢\u0006\u0004\bL\u0010JJ!\u0010M\u001a\u00020\u000f2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u000f0F¢\u0006\u0004\bM\u0010JJ!\u0010N\u001a\u00020\u000f2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u000f0F¢\u0006\u0004\bN\u0010JJ!\u0010O\u001a\u00020\u000f2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u000f0F¢\u0006\u0004\bO\u0010JJ\u0015\u0010R\u001a\u00020\u000f2\u0006\u0010Q\u001a\u00020P¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020\u000f¢\u0006\u0004\bT\u0010\u0011J)\u0010W\u001a\u00020\u000f2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u000f0F2\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bW\u0010XJ\r\u0010Y\u001a\u00020\u000f¢\u0006\u0004\bY\u0010\u0011J\r\u0010Z\u001a\u00020\u000f¢\u0006\u0004\bZ\u0010\u0011J\r\u0010[\u001a\u00020\u000f¢\u0006\u0004\b[\u0010\u0011J\r\u0010\\\u001a\u00020\u000f¢\u0006\u0004\b\\\u0010\u0011J\u0015\u0010_\u001a\u00020\u000f2\u0006\u0010^\u001a\u00020]¢\u0006\u0004\b_\u0010`J\u0015\u0010b\u001a\u00020a2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\bb\u0010cJ\u0017\u0010f\u001a\u00020\u000f2\b\u0010e\u001a\u0004\u0018\u00010d¢\u0006\u0004\bf\u0010gJ\u000f\u0010i\u001a\u0004\u0018\u00010h¢\u0006\u0004\bi\u0010jJ\u0015\u0010l\u001a\u00020\u000f2\u0006\u0010k\u001a\u00020h¢\u0006\u0004\bl\u0010mJ!\u0010n\u001a\u00020\u000f2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u000f0F¢\u0006\u0004\bn\u0010JJ\r\u0010o\u001a\u00020\u000b¢\u0006\u0004\bo\u0010-J\u0015\u0010q\u001a\u00020\u000b2\u0006\u0010p\u001a\u00020.¢\u0006\u0004\bq\u0010rJ\r\u0010s\u001a\u00020\u000b¢\u0006\u0004\bs\u0010-J\u000f\u0010u\u001a\u0004\u0018\u00010t¢\u0006\u0004\bu\u0010vJ\r\u0010w\u001a\u00020\u000f¢\u0006\u0004\bw\u0010\u0011J\r\u0010x\u001a\u00020\u000f¢\u0006\u0004\bx\u0010\u0011J\r\u0010y\u001a\u00020.¢\u0006\u0004\by\u00100J\r\u0010z\u001a\u00020\u000f¢\u0006\u0004\bz\u0010\u0011J\u0017\u0010|\u001a\u00020\u000f2\b\u0010{\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b|\u0010}J\r\u0010~\u001a\u00020\u000f¢\u0006\u0004\b~\u0010\u0011J\r\u0010\u007f\u001a\u00020\u000f¢\u0006\u0004\b\u007f\u0010\u0011J'\u0010\u0083\u0001\u001a\u00020\u000f2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u000b2\n\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u0001¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J&\u0010\u0087\u0001\u001a\u00020\u000b2\b\b\u0002\u0010p\u001a\u00020.2\n\b\u0002\u0010\u0086\u0001\u001a\u00030\u0085\u0001¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0019\u0010\u0089\u0001\u001a\u00020\u000b2\b\b\u0002\u0010p\u001a\u00020.¢\u0006\u0005\b\u0089\u0001\u0010rJ\u000f\u0010\u008a\u0001\u001a\u000201¢\u0006\u0005\b\u008a\u0001\u00103J\u000f\u0010\u008b\u0001\u001a\u000201¢\u0006\u0005\b\u008b\u0001\u00103J\u000f\u0010\u008c\u0001\u001a\u000201¢\u0006\u0005\b\u008c\u0001\u00103J\u000f\u0010\u008d\u0001\u001a\u00020\u000b¢\u0006\u0005\b\u008d\u0001\u0010-J.\u0010\u0090\u0001\u001a\u00020\u000f2\b\u0010\u008f\u0001\u001a\u00030\u008e\u00012\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u000f0F¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0018\u0010\u0093\u0001\u001a\u00020\u000f2\u0007\u0010\u0092\u0001\u001a\u00020\u000b¢\u0006\u0005\b\u0093\u0001\u0010}R\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R.\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R#\u0010§\u0001\u001a\t\u0012\u0004\u0012\u0002010¢\u00018\u0006¢\u0006\u0010\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001R$\u0010«\u0001\u001a\n\u0012\u0005\u0012\u00030¨\u00010¢\u00018\u0006¢\u0006\u0010\n\u0006\b©\u0001\u0010¤\u0001\u001a\u0006\bª\u0001\u0010¦\u0001R#\u0010®\u0001\u001a\t\u0012\u0004\u0012\u0002010¢\u00018\u0006¢\u0006\u0010\n\u0006\b¬\u0001\u0010¤\u0001\u001a\u0006\b\u00ad\u0001\u0010¦\u0001R(\u0010´\u0001\u001a\u00020]8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0005\b³\u0001\u0010`R,\u0010¼\u0001\u001a\u0005\u0018\u00010µ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R$\u0010À\u0001\u001a\n\u0012\u0005\u0012\u00030½\u00010¢\u00018\u0006¢\u0006\u0010\n\u0006\b¾\u0001\u0010¤\u0001\u001a\u0006\b¿\u0001\u0010¦\u0001R#\u0010Ã\u0001\u001a\t\u0012\u0004\u0012\u0002010¢\u00018\u0006¢\u0006\u0010\n\u0006\bÁ\u0001\u0010¤\u0001\u001a\u0006\bÂ\u0001\u0010¦\u0001R,\u0010Ê\u0001\u001a\u00030Ä\u00012\b\u0010Å\u0001\u001a\u00030Ä\u00018\u0006@BX\u0086.¢\u0006\u0010\n\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001R,\u0010\u0082\u0001\u001a\u00030Ë\u00012\b\u0010Å\u0001\u001a\u00030Ë\u00018\u0006@BX\u0086.¢\u0006\u0010\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001R,\u0010Õ\u0001\u001a\u00030Ð\u00012\b\u0010Å\u0001\u001a\u00030Ð\u00018\u0006@BX\u0086.¢\u0006\u0010\n\u0006\bÑ\u0001\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001R,\u0010Û\u0001\u001a\u00030Ö\u00012\b\u0010Å\u0001\u001a\u00030Ö\u00018\u0006@BX\u0086.¢\u0006\u0010\n\u0006\b×\u0001\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001R,\u0010á\u0001\u001a\u00030Ü\u00012\b\u0010Å\u0001\u001a\u00030Ü\u00018\u0006@BX\u0086.¢\u0006\u0010\n\u0006\bÝ\u0001\u0010Þ\u0001\u001a\u0006\bß\u0001\u0010à\u0001R#\u0010ä\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\"0@8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R\u001b\u0010ç\u0001\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u0019\u0010ê\u0001\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R\u001b\u0010í\u0001\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010ì\u0001R \u0010ñ\u0001\u001a\t\u0012\u0004\u0012\u00020\u000f0î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R\u0017\u0010ô\u0001\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001¨\u0006õ\u0001"}, m122960d2 = {"Lso2/e;", "Landroidx/lifecycle/d1;", "Lmd0/uy0;", "flightSearchCriteria", "Lmd0/u40;", "contextInput", "Ltz2/o;", "experimentProvider", "Ltz2/u;", "telemetryProvider", "", "", "features", "<init>", "(Lmd0/uy0;Lmd0/u40;Ltz2/o;Ltz2/u;Ljava/util/List;)V", "", "V3", "()V", "W3", "U3", "Z3", "Y3", "Lq10/k1;", "travelerSelectorFragment", "Q3", "(Lq10/k1;)Lq10/k1;", "X3", "id", "Lmd0/ud1;", "y4", "(Ljava/lang/String;)Lmd0/ud1;", "Lro2/c;", "v3", "()Lro2/c;", "Lc10/a;", "fragment", "A3", "(Lc10/a;)Lmd0/ud1;", "A4", "J4", "Lke/l;", "analytics", "G4", "(Lke/l;)Lkotlin/Unit;", "O3", "()Ljava/lang/String;", "", "u3", "()I", "", "c4", "()Z", "", "data", "", "throwable", "g4", "(Ljava/util/Map;Ljava/lang/Throwable;)V", "d4", "s3", "(Lc10/a;)V", "P4", "(Lmd0/uy0;Ljava/util/List;)Z", "z4", "Ly0/x;", "B3", "()Ly0/x;", "Ll10/c0;", "O4", "()Ll10/c0;", "Lkotlin/Function1;", "Lqo2/b;", "formAction", "o4", "(Lkotlin/jvm/functions/Function1;)V", "n4", "k4", "w4", "r4", "i4", "Lmd0/kl0;", "addHotel", "R4", "(Lmd0/kl0;)V", "B4", "Ls00/b0$c;", "linkData", "p4", "(Lkotlin/jvm/functions/Function1;Ls00/b0$c;)V", "l4", "v4", "m4", "x4", "Lro2/g;", "config", "C4", "(Lro2/g;)V", "Lfp2/m2;", "S3", "(Lmd0/u40;)Lfp2/m2;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "selectedSuggestions", "S4", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;)V", "Lj10/q$b;", "N4", "()Lj10/q$b;", "dateSelector", "Q4", "(Lj10/q$b;)V", "q4", "J3", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "I3", "(I)Ljava/lang/String;", "H3", "Lqr1/d;", "G3", "()Lqr1/d;", "K4", "E4", "K3", "I4", "regionName", "H4", "(Ljava/lang/String;)V", "L4", "M4", "optionValue", "Ll10/q1;", "cabinClass", "F4", "(Ljava/lang/String;Ll10/q1;)V", "Lro2/l;", "locationType", "F3", "(ILro2/l;)Ljava/lang/String;", "x3", "f4", "a4", "b4", "y3", "Lto2/a;", "action", "j4", "(Lto2/a;Lkotlin/jvm/functions/Function1;)V", GrowthMobileProviderImpl.MESSAGE, "h4", "d", "Lmd0/uy0;", "e", "Lmd0/u40;", PhoneLaunchActivity.TAG, "Ltz2/o;", "g", "Ltz2/u;", "h", "Ljava/util/List;", "z3", "()Ljava/util/List;", "setFeatures", "(Ljava/util/List;)V", "Ln0/i1;", "i", "Ln0/i1;", "e4", "()Ln0/i1;", "isFirstLaunch", "Lqo2/f1;", "j", "D3", "fullScreenComponentState", "k", "M3", "showErrorMessage", "l", "Lro2/g;", "getFullScreenComponentConfig", "()Lro2/g;", "setFullScreenComponentConfig", "fullScreenComponentConfig", "Ltz2/v;", "m", "Ltz2/v;", "P3", "()Ltz2/v;", "D4", "(Ltz2/v;)V", "tracking", "Lmd0/zl2;", "n", "L3", "pageLocation", "o", "T3", "warmStart", "Lro2/o;", "value", "p", "Lro2/o;", "R3", "()Lro2/o;", "travelers", "Lro2/a;", "q", "Lro2/a;", "w3", "()Lro2/a;", "Lro2/f;", "r", "Lro2/f;", "C3", "()Lro2/f;", "flightTypeTab", "Lro2/k;", "s", "Lro2/k;", "E3", "()Lro2/k;", "legsManager", "Lro2/m;", "t", "Lro2/m;", "N3", "()Lro2/m;", "softPackages", "u", "Ly0/x;", "flightTypeFragments", Defaults.ABLY_VERSION_PARAM, "Lc10/a;", "mainFragment", "w", "Z", "shouldTrackErrorSummaryNextTime", "x", "Lro2/c;", "cachedFlightSRPParams", "Lkotlin/Function0;", "y", "Lkotlin/jvm/functions/Function0;", "onTabChangedActionPostponedUntilTabLoaded", "z", "Ljava/lang/String;", "viewModelSessionId", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: so2.e */
/* loaded from: classes2.dex */
public final class C69509e extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    public FlightSearchCriteriaInput flightSearchCriteria;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: g, reason: from kotlin metadata */
    public final InterfaceC74589u telemetryProvider;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public List<String> features;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isFirstLaunch;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EnumC62792f1> fullScreenComponentState;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> showErrorMessage;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public FullScreenComponentConfig fullScreenComponentConfig;

    /* renamed from: m, reason: from kotlin metadata */
    public InterfaceC74590v tracking;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<zl2> pageLocation;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> warmStart;

    /* renamed from: p, reason: from kotlin metadata */
    public C65781o travelers;

    /* renamed from: q, reason: from kotlin metadata */
    public C65767a cabinClass;

    /* renamed from: r, reason: from kotlin metadata */
    public C65772f flightTypeTab;

    /* renamed from: s, reason: from kotlin metadata */
    public C65777k legsManager;

    /* renamed from: t, reason: from kotlin metadata */
    public C65779m softPackages;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateMap<ud1, FlightSearchFormFragment> flightTypeFragments;

    /* renamed from: v, reason: from kotlin metadata */
    public FlightSearchFormFragment mainFragment;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean shouldTrackErrorSummaryNextTime;

    /* renamed from: x, reason: from kotlin metadata */
    public FlightSRPParams cachedFlightSRPParams;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> onTabChangedActionPostponedUntilTabLoaded;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final String viewModelSessionId;

    public C69509e(FlightSearchCriteriaInput flightSearchCriteriaInput, @NotNull ContextInput contextInput, @NotNull AbstractC74583o experimentProvider, InterfaceC74589u interfaceC74589u, @NotNull List<String> features) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        Intrinsics.checkNotNullParameter(features, "features");
        this.flightSearchCriteria = flightSearchCriteriaInput;
        this.contextInput = contextInput;
        this.experimentProvider = experimentProvider;
        this.telemetryProvider = interfaceC74589u;
        this.features = features;
        this.isFirstLaunch = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
        this.fullScreenComponentState = C53513x2.m167685f(EnumC62792f1.f250486g, null, 2, null);
        Boolean bool = Boolean.FALSE;
        this.showErrorMessage = C53513x2.m167685f(bool, null, 2, null);
        this.fullScreenComponentConfig = new FullScreenComponentConfig(0, null, 3, null);
        this.pageLocation = C53513x2.m167685f(zl2.f207716l, null, 2, null);
        this.warmStart = C53513x2.m167685f(bool, null, 2, null);
        this.flightTypeFragments = C53493s2.m167621h();
        this.shouldTrackErrorSummaryNextTime = true;
        this.onTabChangedActionPostponedUntilTabLoaded = new Function0() { // from class: so2.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C69509e.m217050u4();
            }
        };
        this.viewModelSessionId = "FSFVM|" + UUID.randomUUID();
    }

    /* renamed from: s4 */
    public static final Unit m217046s4(C69509e c69509e, Function1 function1) {
        FlightSRPParams flightSRPParamsM217115v3 = c69509e.m217115v3();
        if (!Intrinsics.m123810e(c69509e.cachedFlightSRPParams, flightSRPParamsM217115v3)) {
            c69509e.cachedFlightSRPParams = flightSRPParamsM217115v3;
            function1.invoke(new AbstractC62778b.i(flightSRPParamsM217115v3, c69509e.m217101f4()));
        }
        return Unit.f159932a;
    }

    /* renamed from: t3 */
    public static final Unit m217047t3() {
        return Unit.f159932a;
    }

    /* renamed from: t4 */
    public static final Unit m217048t4(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: u3 */
    private final int m217049u3() {
        if (m217055C3().m206382a().getValue() != ud1.f202149g) {
            int i14 = m217061F3(0, EnumC65778l.f264226d).length() > 0 ? 1 : 0;
            if (m217061F3(0, EnumC65778l.f264227e).length() > 0) {
                i14++;
            }
            return m217119x3(0).length() > 0 ? i14 + 1 : i14;
        }
        SnapshotStateList<LegState> snapshotStateListM206426l = m217059E3().m206426l();
        int size = snapshotStateListM206426l != null ? snapshotStateListM206426l.size() : 0;
        int i15 = 0;
        for (int i16 = 0; i16 < size; i16++) {
            if (m217061F3(i16, EnumC65778l.f264226d).length() > 0) {
                i15++;
            }
            if (m217061F3(i16, EnumC65778l.f264227e).length() > 0) {
                i15++;
            }
            if (m217119x3(i16).length() > 0) {
                i15++;
            }
        }
        return i15;
    }

    /* renamed from: u4 */
    public static final Unit m217050u4() {
        return Unit.f159932a;
    }

    /* renamed from: A3 */
    public final ud1 m217051A3(FlightSearchFormFragment fragment) {
        String id4 = fragment.m30915h().get(0).getId();
        return Intrinsics.m123810e(id4, "onewayLeg") ? ud1.f202150h : Intrinsics.m123810e(id4, "roundTripLeg") ? ud1.f202151i : ud1.f202149g;
    }

    /* renamed from: A4 */
    public final void m217052A4() {
        SnapshotStateList<LegState> snapshotStateListM206426l = m217059E3().m206426l();
        int size = snapshotStateListM206426l != null ? snapshotStateListM206426l.size() : 0;
        for (int i14 = 2; i14 < size; i14++) {
            SnapshotStateList<LegState> snapshotStateListM206426l2 = m217059E3().m206426l();
            if (snapshotStateListM206426l2 != null) {
                m217059E3().m206434t(C41063f.m123529p(snapshotStateListM206426l2));
            }
        }
        m217059E3().m206437w();
    }

    @NotNull
    /* renamed from: B3 */
    public final SnapshotStateMap<ud1, FlightSearchFormFragment> m217053B3() {
        return this.flightTypeFragments;
    }

    /* renamed from: B4 */
    public final void m217054B4() {
        InterfaceC53449i1<SoftPackagesState> interfaceC53449i1M206444c = m217077N3().m206444c();
        SoftPackagesState value = m217077N3().m206444c().getValue();
        EGDSBasicCheckBoxFragment addHotel = m217077N3().m206444c().getValue().getAddHotel();
        interfaceC53449i1M206444c.setValue(value.m206447a(addHotel != null ? EGDSBasicCheckBoxFragment.m192582b(addHotel, null, false, null, null, kl0.f194394i, false, null, null, null, 495, null) : null));
    }

    @NotNull
    /* renamed from: C3 */
    public final C65772f m217055C3() {
        C65772f c65772f = this.flightTypeTab;
        if (c65772f != null) {
            return c65772f;
        }
        Intrinsics.m123828w("flightTypeTab");
        return null;
    }

    /* renamed from: C4 */
    public final void m217056C4(@NotNull FullScreenComponentConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.fullScreenComponentConfig = config;
    }

    @NotNull
    /* renamed from: D3 */
    public final InterfaceC53449i1<EnumC62792f1> m217057D3() {
        return this.fullScreenComponentState;
    }

    /* renamed from: D4 */
    public final void m217058D4(InterfaceC74590v interfaceC74590v) {
        this.tracking = interfaceC74590v;
    }

    @NotNull
    /* renamed from: E3 */
    public final C65777k m217059E3() {
        C65777k c65777k = this.legsManager;
        if (c65777k != null) {
            return c65777k;
        }
        Intrinsics.m123828w("legsManager");
        return null;
    }

    /* renamed from: E4 */
    public final void m217060E4() {
        FlightSearchFormFragment.AddLeg addLeg;
        EgdsButton egdsButton;
        EgdsButton.Analytics analytics;
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            FlightSearchFormFragment flightSearchFormFragment = this.flightTypeFragments.get(ud1.f202149g);
            C68042r.m213549l(interfaceC74590v, (flightSearchFormFragment == null || (addLeg = flightSearchFormFragment.getAddLeg()) == null || (egdsButton = addLeg.getEgdsButton()) == null || (analytics = egdsButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
        }
    }

    @NotNull
    /* renamed from: F3 */
    public final String m217061F3(int index, @NotNull EnumC65778l locationType) {
        Intrinsics.checkNotNullParameter(locationType, "locationType");
        return m217059E3().m206425k(m217055C3().m206382a().getValue(), index, locationType);
    }

    /* renamed from: F4 */
    public final void m217062F4(String optionValue, EgdsSearchFormInputField cabinClass) {
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            C68042r.m213549l(interfaceC74590v, C85877f.m269617f(cabinClass, optionValue));
        }
    }

    /* renamed from: G3 */
    public final C62959d m217063G3() {
        FlightSearchFormFragment.AddLeg addLeg;
        EgdsButton egdsButton;
        EgdsButton.Icon icon;
        Icon icon2;
        FlightSearchFormFragment flightSearchFormFragment = this.flightTypeFragments.get(ud1.f202149g);
        if (flightSearchFormFragment == null || (addLeg = flightSearchFormFragment.getAddLeg()) == null || (egdsButton = addLeg.getEgdsButton()) == null || (icon = egdsButton.getIcon()) == null || (icon2 = icon.getIcon()) == null) {
            return null;
        }
        return C62963h.m195969j(icon2, null, null, 3, null);
    }

    /* renamed from: G4 */
    public final Unit m217064G4(ClientSideAnalytics analytics) {
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v == null) {
            return null;
        }
        C68042r.m213549l(interfaceC74590v, analytics);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: H3 */
    public final String m217065H3() {
        FlightSearchFormFragment.AddLeg addLeg;
        EgdsButton egdsButton;
        FlightSearchFormFragment flightSearchFormFragment = this.flightTypeFragments.get(ud1.f202149g);
        String primary = (flightSearchFormFragment == null || (addLeg = flightSearchFormFragment.getAddLeg()) == null || (egdsButton = addLeg.getEgdsButton()) == null) ? null : egdsButton.getPrimary();
        return primary == null ? "" : primary;
    }

    /* renamed from: H4 */
    public final void m217066H4(String regionName) {
        EgdsSearchFormLocationField.ChangeAnalytics changeAnalytics;
        InterfaceC53449i1<EgdsSearchFormLocationField> interfaceC53449i1M206439y = m217059E3().m206439y(m217055C3().m206382a().getValue(), this.fullScreenComponentConfig);
        EgdsSearchFormLocationField value = interfaceC53449i1M206439y != null ? interfaceC53449i1M206439y.getValue() : null;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment = (value == null || (changeAnalytics = value.getChangeAnalytics()) == null) ? null : changeAnalytics.getSearchFormClientSideAnalyticsFragment();
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            String linkName = searchFormClientSideAnalyticsFragment != null ? searchFormClientSideAnalyticsFragment.getLinkName() : null;
            if (linkName == null) {
                linkName = "";
            }
            C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(linkName, (searchFormClientSideAnalyticsFragment != null ? searchFormClientSideAnalyticsFragment.getReferrerId() : null) + TypeaheadConstants.DOT_VALUE + regionName, searchFormClientSideAnalyticsFragment != null ? searchFormClientSideAnalyticsFragment.getEventType() : null));
        }
    }

    @NotNull
    /* renamed from: I3 */
    public final String m217067I3(int index) {
        FlightSearchFormFragment.LegHeading legHeading;
        EgdsBasicLocalizedText egdsBasicLocalizedText;
        FlightSearchFormFragment flightSearchFormFragment = this.flightTypeFragments.get(ud1.f202149g);
        String template = (flightSearchFormFragment == null || (legHeading = flightSearchFormFragment.getLegHeading()) == null || (egdsBasicLocalizedText = legHeading.getEgdsBasicLocalizedText()) == null) ? null : egdsBasicLocalizedText.getTemplate();
        return (template == null || !StringsKt.m130301U(template, "${legNumber}", false, 2, null)) ? String.valueOf(index) : C41405k.m130407J(template, "${legNumber}", String.valueOf(index), false, 4, null);
    }

    /* renamed from: I4 */
    public final void m217068I4() {
        EgdsSearchFormLocationField.CloseAnalytics closeAnalytics;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        InterfaceC53449i1<EgdsSearchFormLocationField> interfaceC53449i1M206439y = m217059E3().m206439y(m217055C3().m206382a().getValue(), this.fullScreenComponentConfig);
        ClientSideAnalytics clientSideAnalyticsM232872d = null;
        EgdsSearchFormLocationField value = interfaceC53449i1M206439y != null ? interfaceC53449i1M206439y.getValue() : null;
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            if (value != null && (closeAnalytics = value.getCloseAnalytics()) != null && (searchFormClientSideAnalyticsFragment = closeAnalytics.getSearchFormClientSideAnalyticsFragment()) != null) {
                clientSideAnalyticsM232872d = C73824t.m232872d(searchFormClientSideAnalyticsFragment);
            }
            C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM232872d);
        }
    }

    @NotNull
    /* renamed from: J3 */
    public final String m217069J3() {
        FlightSearchFormFragment.RemoveLeg removeLeg;
        EgdsButton egdsButton;
        FlightSearchFormFragment flightSearchFormFragment = this.flightTypeFragments.get(ud1.f202149g);
        String primary = (flightSearchFormFragment == null || (removeLeg = flightSearchFormFragment.getRemoveLeg()) == null || (egdsButton = removeLeg.getEgdsButton()) == null) ? null : egdsButton.getPrimary();
        return primary == null ? "" : primary;
    }

    /* renamed from: J4 */
    public final void m217070J4() {
        EgdsSearchFormLocationField.Action action;
        OpenTypeaheadActionFragment openTypeaheadActionFragment;
        OpenTypeaheadActionFragment.Analytics analytics;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        InterfaceC53449i1<EgdsSearchFormLocationField> interfaceC53449i1M206439y = m217059E3().m206439y(m217055C3().m206382a().getValue(), this.fullScreenComponentConfig);
        ClientSideAnalytics clientSideAnalyticsM232872d = null;
        EgdsSearchFormLocationField value = interfaceC53449i1M206439y != null ? interfaceC53449i1M206439y.getValue() : null;
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            if (value != null && (action = value.getAction()) != null && (openTypeaheadActionFragment = action.getOpenTypeaheadActionFragment()) != null && (analytics = openTypeaheadActionFragment.getAnalytics()) != null && (searchFormClientSideAnalyticsFragment = analytics.getSearchFormClientSideAnalyticsFragment()) != null) {
                clientSideAnalyticsM232872d = C73824t.m232872d(searchFormClientSideAnalyticsFragment);
            }
            C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM232872d);
        }
    }

    /* renamed from: K3 */
    public final int m217071K3() {
        Integer maxAllowedLegs;
        FlightSearchFormFragment flightSearchFormFragment = this.flightTypeFragments.get(ud1.f202149g);
        if (flightSearchFormFragment == null || (maxAllowedLegs = flightSearchFormFragment.getMaxAllowedLegs()) == null) {
            return 5;
        }
        return maxAllowedLegs.intValue();
    }

    /* renamed from: K4 */
    public final void m217072K4() {
        FlightSearchFormFragment.RemoveLeg removeLeg;
        EgdsButton egdsButton;
        EgdsButton.Analytics analytics;
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            FlightSearchFormFragment flightSearchFormFragment = this.flightTypeFragments.get(ud1.f202149g);
            C68042r.m213549l(interfaceC74590v, (flightSearchFormFragment == null || (removeLeg = flightSearchFormFragment.getRemoveLeg()) == null || (egdsButton = removeLeg.getEgdsButton()) == null || (analytics = egdsButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
        }
    }

    @NotNull
    /* renamed from: L3 */
    public final InterfaceC53449i1<zl2> m217073L3() {
        return this.pageLocation;
    }

    /* renamed from: L4 */
    public final void m217074L4() {
        FlightSearchFormFragment.ErrorSummary errorSummary;
        EGDSErrorSummaryFragment eGDSErrorSummaryFragment;
        EGDSErrorSummaryFragment.ImpressionAnalytics impressionAnalytics;
        ClientSideImpressionEventAnalyticsFragment clientSideImpressionEventAnalyticsFragment;
        if (this.shouldTrackErrorSummaryNextTime) {
            this.shouldTrackErrorSummaryNextTime = false;
            InterfaceC74590v interfaceC74590v = this.tracking;
            if (interfaceC74590v != null) {
                FlightSearchFormFragment flightSearchFormFragment = this.mainFragment;
                ClientSideAnalytics clientSideAnalyticsM232874f = null;
                if (flightSearchFormFragment != null && (errorSummary = flightSearchFormFragment.getErrorSummary()) != null && (eGDSErrorSummaryFragment = errorSummary.getEGDSErrorSummaryFragment()) != null && (impressionAnalytics = eGDSErrorSummaryFragment.getImpressionAnalytics()) != null && (clientSideImpressionEventAnalyticsFragment = impressionAnalytics.getClientSideImpressionEventAnalyticsFragment()) != null) {
                    clientSideAnalyticsM232874f = C73824t.m232874f(clientSideImpressionEventAnalyticsFragment, null, 1, null);
                }
                C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM232874f);
            }
        }
    }

    @NotNull
    /* renamed from: M3 */
    public final InterfaceC53449i1<Boolean> m217075M3() {
        return this.showErrorMessage;
    }

    /* renamed from: M4 */
    public final void m217076M4() {
        EGDSSecondaryButtonSwapperFragment.Analytics analytics;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        EGDSSecondaryButtonSwapperFragment eGDSSecondaryButtonSwapperFragmentM206423i = m217059E3().m206423i(m217055C3().m206382a().getValue(), this.fullScreenComponentConfig);
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            C68042r.m213549l(interfaceC74590v, (eGDSSecondaryButtonSwapperFragmentM206423i == null || (analytics = eGDSSecondaryButtonSwapperFragmentM206423i.getAnalytics()) == null || (searchFormClientSideAnalyticsFragment = analytics.getSearchFormClientSideAnalyticsFragment()) == null) ? null : C73824t.m232872d(searchFormClientSideAnalyticsFragment));
        }
    }

    @NotNull
    /* renamed from: N3 */
    public final C65779m m217077N3() {
        C65779m c65779m = this.softPackages;
        if (c65779m != null) {
            return c65779m;
        }
        Intrinsics.m123828w("softPackages");
        return null;
    }

    /* renamed from: N4 */
    public final EGDSOpenDatePickerActionFragment.DatePicker m217078N4() {
        InterfaceC53449i1<EgdsSearchFormDatePickerField> interfaceC53449i1M206404c;
        EgdsSearchFormDatePickerField value;
        EgdsSearchFormDatePickerField.Action action;
        EGDSOpenDatePickerActionFragment eGDSOpenDatePickerActionFragment;
        LegState legStateM206438x = m217059E3().m206438x(m217055C3().m206382a().getValue(), this.fullScreenComponentConfig);
        if (legStateM206438x == null || (interfaceC53449i1M206404c = legStateM206438x.m206404c()) == null || (value = interfaceC53449i1M206404c.getValue()) == null || (action = value.getAction()) == null || (eGDSOpenDatePickerActionFragment = action.getEGDSOpenDatePickerActionFragment()) == null) {
            return null;
        }
        return eGDSOpenDatePickerActionFragment.getDatePicker();
    }

    /* renamed from: O3 */
    public final String m217079O3() {
        return m217077N3().m206443b(m217059E3().m206428n());
    }

    /* renamed from: O4 */
    public final EGDSSearchFormButtonFragment m217080O4() {
        FlightSearchFormFragment.Search search;
        FlightSearchFormFragment flightSearchFormFragment = this.mainFragment;
        if (flightSearchFormFragment == null || (search = flightSearchFormFragment.getSearch()) == null) {
            return null;
        }
        return search.getEGDSSearchFormButtonFragment();
    }

    /* renamed from: P3, reason: from getter */
    public final InterfaceC74590v getTracking() {
        return this.tracking;
    }

    /* renamed from: P4 */
    public final boolean m217082P4(FlightSearchCriteriaInput flightSearchCriteria, @NotNull List<String> features) {
        Intrinsics.checkNotNullParameter(features, "features");
        if (Intrinsics.m123810e(this.flightSearchCriteria, flightSearchCriteria) && Intrinsics.m123810e(this.features, features)) {
            return false;
        }
        this.flightSearchCriteria = flightSearchCriteria;
        this.features = features;
        return true;
    }

    /* renamed from: Q3 */
    public final EgdsSearchFormTravelersField m217083Q3(EgdsSearchFormTravelersField travelerSelectorFragment) {
        EgdsSearchFormTravelersField.Action actionM192744b;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragmentM192805b;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment;
        EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragmentM192685b;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment2;
        EGDSOpenTravelerSelectorActionFragment.TravelerSelector travelerSelector;
        EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment;
        FlightSearchFormFragment.TravelersComposition travelersComposition;
        FlightSearchFormTravelersCompositionFragment flightSearchFormTravelersCompositionFragment;
        FlightSearchFormFragment.TravelersComposition travelersComposition2;
        FlightSearchFormTravelersCompositionFragment flightSearchFormTravelersCompositionFragment2;
        FlightSearchFormFragment.TravelersComposition travelersComposition3;
        FlightSearchFormTravelersCompositionFragment flightSearchFormTravelersCompositionFragment3;
        FlightSearchFormTravelersCompositionFragment.LabelTemplate labelTemplate;
        EGDSOpenTravelerSelectorActionFragment.TravelerSelector travelerSelectorM269643O = C85879h.m269643O(travelerSelectorFragment);
        FlightSearchFormFragment flightSearchFormFragment = this.mainFragment;
        SearchToolsEgdsLocalizedText searchToolsEgdsLocalizedText = (flightSearchFormFragment == null || (travelersComposition3 = flightSearchFormFragment.getTravelersComposition()) == null || (flightSearchFormTravelersCompositionFragment3 = travelersComposition3.getFlightSearchFormTravelersCompositionFragment()) == null || (labelTemplate = flightSearchFormTravelersCompositionFragment3.getLabelTemplate()) == null) ? null : labelTemplate.getSearchToolsEgdsLocalizedText();
        if (travelerSelectorM269643O == null || searchToolsEgdsLocalizedText == null) {
            return travelerSelectorFragment;
        }
        FlightSearchFormFragment flightSearchFormFragment2 = this.mainFragment;
        String label = (flightSearchFormFragment2 == null || (travelersComposition2 = flightSearchFormFragment2.getTravelersComposition()) == null || (flightSearchFormTravelersCompositionFragment2 = travelersComposition2.getFlightSearchFormTravelersCompositionFragment()) == null) ? null : flightSearchFormTravelersCompositionFragment2.getLabel();
        EgdsSearchFormTravelersField.Action action = travelerSelectorFragment.getAction();
        if (action != null) {
            EgdsSearchFormTravelersField.Action action2 = travelerSelectorFragment.getAction();
            if (action2 == null || (eGDSOpenTravelerSelectorActionFragment = action2.getEGDSOpenTravelerSelectorActionFragment()) == null) {
                eGDSOpenTravelerSelectorActionFragmentM192805b = null;
            } else {
                EgdsSearchFormTravelersField.Action action3 = travelerSelectorFragment.getAction();
                if (action3 == null || (eGDSOpenTravelerSelectorActionFragment2 = action3.getEGDSOpenTravelerSelectorActionFragment()) == null || (travelerSelector = eGDSOpenTravelerSelectorActionFragment2.getTravelerSelector()) == null || (eGDSBasicTravelerSelectorFragment = travelerSelector.getEGDSBasicTravelerSelectorFragment()) == null) {
                    eGDSBasicTravelerSelectorFragmentM192685b = null;
                } else {
                    FlightSearchFormFragment flightSearchFormFragment3 = this.mainFragment;
                    String title = (flightSearchFormFragment3 == null || (travelersComposition = flightSearchFormFragment3.getTravelersComposition()) == null || (flightSearchFormTravelersCompositionFragment = travelersComposition.getFlightSearchFormTravelersCompositionFragment()) == null) ? null : flightSearchFormTravelersCompositionFragment.getTitle();
                    if (title == null) {
                        title = "";
                    }
                    eGDSBasicTravelerSelectorFragmentM192685b = EGDSBasicTravelerSelectorFragment.m192685b(eGDSBasicTravelerSelectorFragment, null, null, title, null, null, null, null, 123, null);
                }
                eGDSOpenTravelerSelectorActionFragmentM192805b = EGDSOpenTravelerSelectorActionFragment.m192805b(eGDSOpenTravelerSelectorActionFragment, null, EGDSOpenTravelerSelectorActionFragment.TravelerSelector.m192811b(travelerSelectorM269643O, null, null, eGDSBasicTravelerSelectorFragmentM192685b, 3, null), 1, null);
            }
            actionM192744b = EgdsSearchFormTravelersField.Action.m192744b(action, null, eGDSOpenTravelerSelectorActionFragmentM192805b, 1, null);
        } else {
            actionM192744b = null;
        }
        EgdsSearchFormTravelersField.LabelTemplate labelTemplate2 = travelerSelectorFragment.getLabelTemplate();
        return EgdsSearchFormTravelersField.m192729b(travelerSelectorFragment, actionM192744b, null, null, null, label, labelTemplate2 != null ? EgdsSearchFormTravelersField.LabelTemplate.m192748b(labelTemplate2, null, searchToolsEgdsLocalizedText, 1, null) : null, null, null, null, false, null, null, null, 8142, null);
    }

    /* renamed from: Q4 */
    public final void m217084Q4(@NotNull EGDSOpenDatePickerActionFragment.DatePicker dateSelector) {
        Intrinsics.checkNotNullParameter(dateSelector, "dateSelector");
        boolean zBooleanValue = this.showErrorMessage.getValue().booleanValue();
        this.showErrorMessage.setValue(Boolean.FALSE);
        m217059E3().m206440z(m217055C3().m206382a().getValue(), this.fullScreenComponentConfig, dateSelector);
        if (zBooleanValue) {
            this.showErrorMessage.setValue(Boolean.TRUE);
        }
    }

    @NotNull
    /* renamed from: R3 */
    public final C65781o m217085R3() {
        C65781o c65781o = this.travelers;
        if (c65781o != null) {
            return c65781o;
        }
        Intrinsics.m123828w("travelers");
        return null;
    }

    /* renamed from: R4 */
    public final void m217086R4(@NotNull kl0 addHotel) {
        Intrinsics.checkNotNullParameter(addHotel, "addHotel");
        InterfaceC53449i1<SoftPackagesState> interfaceC53449i1M206444c = m217077N3().m206444c();
        SoftPackagesState value = m217077N3().m206444c().getValue();
        EGDSBasicCheckBoxFragment addHotel2 = m217077N3().m206444c().getValue().getAddHotel();
        interfaceC53449i1M206444c.setValue(value.m206447a(addHotel2 != null ? EGDSBasicCheckBoxFragment.m192582b(addHotel2, null, false, null, null, addHotel, false, null, null, null, 495, null) : null));
        if (C85879h.m269647S(addHotel)) {
            EGDSBasicCheckBoxFragment addHotel3 = m217077N3().m206444c().getValue().getAddHotel();
            if (addHotel3 != null) {
                m217077N3().m206445d(addHotel3, this.tracking);
                return;
            }
            return;
        }
        EGDSBasicCheckBoxFragment addHotel4 = m217077N3().m206444c().getValue().getAddHotel();
        if (addHotel4 != null) {
            m217077N3().m206446e(addHotel4, this.tracking);
        }
    }

    @NotNull
    /* renamed from: S3 */
    public final TypeaheadData m217087S3(@NotNull ContextInput contextInput) {
        RegionNames regionNames;
        FlightSearchFormFragment.SearchLocation searchLocation;
        EgdsSearchFormLocationField value;
        EgdsSearchFormLocationField.Action action;
        OpenTypeaheadActionFragment openTypeaheadActionFragment;
        OpenTypeaheadActionFragment.Info info;
        EgdsSearchFormLocationField value2;
        AbstractC46506w0<String> abstractC46506w0M148364c;
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        InterfaceC53449i1<EgdsSearchFormLocationField> interfaceC53449i1M206439y = m217059E3().m206439y(m217055C3().m206382a().getValue(), this.fullScreenComponentConfig);
        SuggestionV4 suggestionV4M206431q = m217059E3().m206431q(this.fullScreenComponentConfig);
        IdentityInput identityInputM146515a = contextInput.m158964h().m146515a();
        String strM146515a = (identityInputM146515a == null || (abstractC46506w0M148364c = identityInputM146515a.m148364c()) == null) ? null : abstractC46506w0M148364c.m146515a();
        String str = strM146515a == null ? "" : strM146515a;
        String duaid = identityInputM146515a != null ? identityInputM146515a.getDuaid() : null;
        String str2 = duaid == null ? "" : duaid;
        int siteId = contextInput.getSiteId();
        String locale = contextInput.getLocale();
        String label = (interfaceC53449i1M206439y == null || (value2 = interfaceC53449i1M206439y.getValue()) == null) ? null : value2.getLabel();
        String str3 = label == null ? "" : label;
        TypeaheadInfoFragment typeaheadInfoFragment = (interfaceC53449i1M206439y == null || (value = interfaceC53449i1M206439y.getValue()) == null || (action = value.getAction()) == null || (openTypeaheadActionFragment = action.getOpenTypeaheadActionFragment()) == null || (info = openTypeaheadActionFragment.getInfo()) == null) ? null : info.getTypeaheadInfoFragment();
        boolean z14 = m217055C3().m206382a().getValue() != ud1.f202149g;
        FlightSearchFormFragment flightSearchFormFragment = this.mainFragment;
        SearchLocationFragment searchLocationFragment = (flightSearchFormFragment == null || (searchLocation = flightSearchFormFragment.getSearchLocation()) == null) ? null : searchLocation.getSearchLocationFragment();
        EgdsSearchFormLocationField value3 = interfaceC53449i1M206439y != null ? interfaceC53449i1M206439y.getValue() : null;
        String primaryDisplayName = (suggestionV4M206431q == null || (regionNames = suggestionV4M206431q.getRegionNames()) == null) ? null : regionNames.getPrimaryDisplayName();
        String str4 = primaryDisplayName == null ? "" : primaryDisplayName;
        SuggestionV4 suggestionV4M206431q2 = m217059E3().m206431q(this.fullScreenComponentConfig);
        return new TypeaheadData(str, str2, siteId, locale, str3, str4, null, null, null, typeaheadInfoFragment, searchLocationFragment, value3, false, null, false, z14, null, null, null, null, this.fullScreenComponentConfig.getLocationDirection() == EnumC65778l.f264227e, false, "MMM d", suggestionV4M206431q2 != null ? suggestionV4M206431q2.getCoordinates() : null, null, false, false, false, false, null, 1060073920, null);
    }

    /* renamed from: S4 */
    public final void m217088S4(SuggestionV4 selectedSuggestions) {
        m217059E3().m206415E(selectedSuggestions, this.fullScreenComponentConfig);
    }

    @NotNull
    /* renamed from: T3 */
    public final InterfaceC53449i1<Boolean> m217089T3() {
        return this.warmStart;
    }

    /* renamed from: U3 */
    public final void m217090U3() {
        List<FlightSearchFormFragment.Element> listM30911d;
        Object next;
        FlightSearchFormFragment flightSearchFormFragment = this.mainFragment;
        EgdsSearchFormInputField egdsSearchFormInputField = null;
        if (flightSearchFormFragment != null && (listM30911d = flightSearchFormFragment.m30911d()) != null) {
            Iterator<T> it = listM30911d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((FlightSearchFormFragment.Element) next).getEgdsSearchFormInputField() != null) {
                        break;
                    }
                }
            }
            FlightSearchFormFragment.Element element = (FlightSearchFormFragment.Element) next;
            if (element != null) {
                egdsSearchFormInputField = element.getEgdsSearchFormInputField();
            }
        }
        this.cabinClass = new C65767a(egdsSearchFormInputField);
    }

    /* renamed from: V3 */
    public final void m217091V3() {
        m217093X3();
        m217090U3();
        m217095Z3();
        m217092W3();
        m217094Y3();
    }

    /* renamed from: W3 */
    public final void m217092W3() {
        this.legsManager = new C65777k();
    }

    /* renamed from: X3 */
    public final void m217093X3() {
        EgdsSearchFormInputField egdsSearchFormInputFieldM253066h;
        FlightSearchFormFragment.FlightTypeSelector flightTypeSelector;
        List<FlightSearchFormFragment.Leg> listM30915h;
        FlightSearchFormFragment.Leg leg;
        FlightSearchFormFragment flightSearchFormFragment = this.mainFragment;
        ud1 ud1VarM217122y4 = m217122y4((flightSearchFormFragment == null || (listM30915h = flightSearchFormFragment.m30915h()) == null || (leg = (FlightSearchFormFragment.Leg) CollectionsKt.m123365x0(listM30915h, 0)) == null) ? null : leg.getId());
        FlightSearchFormFragment flightSearchFormFragment2 = this.mainFragment;
        if (flightSearchFormFragment2 == null || (flightTypeSelector = flightSearchFormFragment2.getFlightTypeSelector()) == null || (egdsSearchFormInputFieldM253066h = flightTypeSelector.getEgdsSearchFormInputField()) == null) {
            egdsSearchFormInputFieldM253066h = C80115g.f330968a.m253066h(ud1VarM217122y4, C41080w.m123628d(ud1VarM217122y4));
        }
        this.flightTypeTab = new C65772f(egdsSearchFormInputFieldM253066h);
    }

    /* renamed from: Y3 */
    public final void m217094Y3() {
        FlightSearchFormFragment.SoftPackages softPackages;
        SoftPackagesFragment softPackagesFragment;
        List<FlightSearchFormFragment.Leg> listM30915h;
        FlightSearchFormFragment.Leg leg;
        FlightSearchFormFragment flightSearchFormFragment = this.mainFragment;
        SoftPackagesFragment softPackagesFragment2 = null;
        ud1 ud1VarM217122y4 = m217122y4((flightSearchFormFragment == null || (listM30915h = flightSearchFormFragment.m30915h()) == null || (leg = (FlightSearchFormFragment.Leg) CollectionsKt.m123365x0(listM30915h, 0)) == null) ? null : leg.getId());
        FlightSearchFormFragment flightSearchFormFragment2 = this.mainFragment;
        if (flightSearchFormFragment2 == null || (softPackages = flightSearchFormFragment2.getSoftPackages()) == null || (softPackagesFragment = softPackages.getSoftPackagesFragment()) == null) {
            FlightSearchFormFragment.SoftPackages softPackages2 = C80115g.m253058g(C80115g.f330968a, ud1VarM217122y4, null, false, false, false, 30, null).getSoftPackages();
            if (softPackages2 != null) {
                softPackagesFragment2 = softPackages2.getSoftPackagesFragment();
            }
        } else {
            softPackagesFragment2 = softPackagesFragment;
        }
        this.softPackages = new C65779m(softPackagesFragment2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* renamed from: Z3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m217095Z3() {
        /*
            r4 = this;
            c10.a r0 = r4.mainFragment
            r1 = 0
            if (r0 == 0) goto L31
            java.util.List r0 = r0.m30911d()
            if (r0 == 0) goto L31
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L11:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L25
            java.lang.Object r2 = r0.next()
            r3 = r2
            c10.a$d r3 = (c10.FlightSearchFormFragment.Element) r3
            q10.k1 r3 = r3.getEgdsSearchFormTravelersField()
            if (r3 == 0) goto L11
            goto L26
        L25:
            r2 = r1
        L26:
            c10.a$d r2 = (c10.FlightSearchFormFragment.Element) r2
            if (r2 == 0) goto L31
            q10.k1 r0 = r2.getEgdsSearchFormTravelersField()
            if (r0 == 0) goto L31
            goto L39
        L31:
            wo2.g r0 = wo2.C80115g.f330968a
            r2 = 3
            r3 = 0
            q10.k1 r0 = wo2.C80115g.m253059q(r0, r3, r3, r2, r1)
        L39:
            boolean r2 = r4.m217097b4()
            if (r2 == 0) goto L5b
            ro2.o r1 = new ro2.o
            q10.k1 r0 = r4.m217083Q3(r0)
            ro2.a r2 = r4.m217117w3()
            n0.i1 r2 = r2.m206365b()
            java.lang.Object r2 = r2.getValue()
            sb3.t r2 = (sb3.Option) r2
            java.lang.String r2 = r2.getLabel()
            r1.<init>(r0, r2)
            goto L62
        L5b:
            ro2.o r2 = new ro2.o
            r3 = 2
            r2.<init>(r0, r1, r3, r1)
            r1 = r2
        L62:
            r4.travelers = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: so2.C69509e.m217095Z3():void");
    }

    /* renamed from: a4 */
    public final boolean m217096a4() {
        return this.experimentProvider.resolveExperimentAndLog(EnumC78671a.f322525i.getId()).isVariant1();
    }

    /* renamed from: b4 */
    public final boolean m217097b4() {
        if (this.pageLocation.getValue() == zl2.f207716l) {
            return this.experimentProvider.resolveExperimentAndLog(EnumC78671a.f322537l.getId()).isVariant1() || m217098c4();
        }
        return false;
    }

    /* renamed from: c4 */
    public final boolean m217098c4() {
        return this.warmStart.getValue().booleanValue() && this.experimentProvider.resolveExperiment(EnumC78671a.f322541m.getId()).isVariant1();
    }

    /* renamed from: d4 */
    public final boolean m217099d4() {
        return (this.travelers == null || this.cabinClass == null || this.flightTypeTab == null || this.legsManager == null) ? false : true;
    }

    @NotNull
    /* renamed from: e4 */
    public final InterfaceC53449i1<Boolean> m217100e4() {
        return this.isFirstLaunch;
    }

    /* renamed from: f4 */
    public final boolean m217101f4() {
        return m217059E3().m206432r(m217055C3().m206382a().getValue()) && m217049u3() == 0;
    }

    /* renamed from: g4 */
    public final void m217102g4(Map<String, String> data, Throwable throwable) {
        InterfaceC74589u interfaceC74589u;
        if (this.experimentProvider.resolveExperiment(EnumC78671a.f322451S.getId()).isControl() || (interfaceC74589u = this.telemetryProvider) == null) {
            return;
        }
        InterfaceC74589u.a.m234666c(interfaceC74589u, new SystemEvent("FlightSearchFormEvent", EnumC86408b.f356599d), C76130a.m238399a(data, this.contextInput, this.viewModelSessionId), null, throwable, 4, null);
    }

    /* renamed from: h4 */
    public final void m217103h4(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            FlightSRPParams flightSRPParamsM217115v3 = m217115v3();
            m217102g4(C41077t.m123594n(TuplesKt.m122991a(GrowthMobileProviderImpl.MESSAGE, message), TuplesKt.m122991a("event", "logFlightViewModelSnapshot"), TuplesKt.m122991a("flightsTripType", flightSRPParamsM217115v3.getFlightsTripType().toString()), TuplesKt.m122991a("adults", String.valueOf(flightSRPParamsM217115v3.getAdults())), TuplesKt.m122991a("children", flightSRPParamsM217115v3.m206371d().toString()), TuplesKt.m122991a("infantsInSeat", flightSRPParamsM217115v3.m206373f().toString()), TuplesKt.m122991a("infantsOnLap", flightSRPParamsM217115v3.m206374g().toString()), TuplesKt.m122991a("legs", flightSRPParamsM217115v3.m206375h().toString())), null);
        } catch (Exception e14) {
            m217102g4(C41077t.m123594n(TuplesKt.m122991a(GrowthMobileProviderImpl.MESSAGE, message), TuplesKt.m122991a("event", "paramsFlightSnapshotError")), e14);
        }
    }

    /* renamed from: i4 */
    public final void m217104i4(@NotNull Function1<? super AbstractC62778b, Unit> formAction) {
        Intrinsics.checkNotNullParameter(formAction, "formAction");
        FlightSRPParams flightSRPParamsM217115v3 = m217115v3();
        if (Intrinsics.m123810e(this.cachedFlightSRPParams, flightSRPParamsM217115v3)) {
            return;
        }
        this.cachedFlightSRPParams = flightSRPParamsM217115v3;
        formAction.invoke(new AbstractC62778b.b(flightSRPParamsM217115v3, m217101f4()));
    }

    /* renamed from: j4 */
    public final void m217105j4(@NotNull InterfaceC73805a action, @NotNull Function1<? super AbstractC62778b, Unit> formAction) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(formAction, "formAction");
        if (action instanceof InterfaceC73805a.OnCabinClassChanged) {
            Option selectedOption = ((InterfaceC73805a.OnCabinClassChanged) action).getSelectedOption();
            m217117w3().m206365b().setValue(selectedOption);
            m217085R3().m206461m(selectedOption.getLabel());
            m217062F4(selectedOption.getIdentifier(), m217117w3().getCabinClassFragment());
            m217106k4(formAction);
            return;
        }
        if (!(action instanceof InterfaceC73805a.b)) {
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            EgdsSearchFormInputField cabinClassFragment = m217117w3().getCabinClassFragment();
            C68042r.m213549l(interfaceC74590v, cabinClassFragment != null ? C85877f.m269613b(cabinClassFragment) : null);
        }
    }

    /* renamed from: k4 */
    public final void m217106k4(@NotNull Function1<? super AbstractC62778b, Unit> formAction) {
        Intrinsics.checkNotNullParameter(formAction, "formAction");
        FlightSRPParams flightSRPParamsM217115v3 = m217115v3();
        if (Intrinsics.m123810e(this.cachedFlightSRPParams, flightSRPParamsM217115v3)) {
            return;
        }
        this.cachedFlightSRPParams = flightSRPParamsM217115v3;
        formAction.invoke(new AbstractC62778b.c(flightSRPParamsM217115v3, m217101f4()));
    }

    /* renamed from: l4 */
    public final void m217107l4() {
        this.fullScreenComponentState.setValue(EnumC62792f1.f250484e);
    }

    /* renamed from: m4 */
    public final void m217108m4() {
        this.fullScreenComponentState.setValue(EnumC62792f1.f250486g);
    }

    /* renamed from: n4 */
    public final void m217109n4(@NotNull Function1<? super AbstractC62778b, Unit> formAction) {
        Intrinsics.checkNotNullParameter(formAction, "formAction");
        FlightSRPParams flightSRPParamsM217115v3 = m217115v3();
        if (Intrinsics.m123810e(this.cachedFlightSRPParams, flightSRPParamsM217115v3)) {
            return;
        }
        this.cachedFlightSRPParams = flightSRPParamsM217115v3;
        formAction.invoke(new AbstractC62778b.d(flightSRPParamsM217115v3, m217101f4()));
    }

    /* renamed from: o4 */
    public final void m217110o4(@NotNull Function1<? super AbstractC62778b, Unit> formAction) {
        FlightSearchFormFragment.Search search;
        EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment;
        EGDSSearchFormButtonFragment.OnClick onClick;
        EGDSSubmitSearchFormActionFragment eGDSSubmitSearchFormActionFragment;
        EGDSSubmitSearchFormActionFragment.Analytics analytics;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        Intrinsics.checkNotNullParameter(formAction, "formAction");
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            FlightSearchFormFragment flightSearchFormFragment = this.mainFragment;
            C68042r.m213549l(interfaceC74590v, (flightSearchFormFragment == null || (search = flightSearchFormFragment.getSearch()) == null || (eGDSSearchFormButtonFragment = search.getEGDSSearchFormButtonFragment()) == null || (onClick = eGDSSearchFormButtonFragment.getOnClick()) == null || (eGDSSubmitSearchFormActionFragment = onClick.getEGDSSubmitSearchFormActionFragment()) == null || (analytics = eGDSSubmitSearchFormActionFragment.getAnalytics()) == null || (searchFormClientSideAnalyticsFragment = analytics.getSearchFormClientSideAnalyticsFragment()) == null) ? null : C73824t.m232872d(searchFormClientSideAnalyticsFragment));
        }
        this.showErrorMessage.setValue(Boolean.TRUE);
        if (m217101f4()) {
            FlightSRPParams flightSRPParamsM217115v3 = m217115v3();
            this.cachedFlightSRPParams = flightSRPParamsM217115v3;
            formAction.invoke(new AbstractC62778b.f(flightSRPParamsM217115v3));
        }
    }

    /* renamed from: p4 */
    public final void m217111p4(@NotNull Function1<? super AbstractC62778b, Unit> formAction, @NotNull SearchLocationItemWithLinkFragment.Link linkData) {
        Intrinsics.checkNotNullParameter(formAction, "formAction");
        Intrinsics.checkNotNullParameter(linkData, "linkData");
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            ClientSideIncludeUISPrimeAnalytics clientSideIncludeUISPrimeAnalytics = linkData.getAnalytics().getClientSideIncludeUISPrimeAnalytics();
            C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(clientSideIncludeUISPrimeAnalytics.getLinkName(), clientSideIncludeUISPrimeAnalytics.getReferrerId(), clientSideIncludeUISPrimeAnalytics.getEventType()));
        }
        formAction.invoke(new AbstractC62778b.g(new SuggestionLink(linkData.getResource().getValue(), linkData.getTarget().name(), linkData.getUseRelativePath())));
    }

    /* renamed from: q4 */
    public final void m217112q4(@NotNull Function1<? super AbstractC62778b, Unit> formAction) {
        Intrinsics.checkNotNullParameter(formAction, "formAction");
        m217059E3().m206436v(this.fullScreenComponentConfig);
        FlightSRPParams flightSRPParamsM217115v3 = m217115v3();
        if (Intrinsics.m123810e(this.cachedFlightSRPParams, flightSRPParamsM217115v3)) {
            return;
        }
        this.cachedFlightSRPParams = flightSRPParamsM217115v3;
        formAction.invoke(new AbstractC62778b.h(flightSRPParamsM217115v3, m217101f4()));
    }

    /* renamed from: r4 */
    public final void m217113r4(@NotNull final Function1<? super AbstractC62778b, Unit> formAction) {
        Intrinsics.checkNotNullParameter(formAction, "formAction");
        final Function0 function0 = new Function0() { // from class: so2.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C69509e.m217046s4(this.f278566d, formAction);
            }
        };
        if (m217059E3().m206432r(m217055C3().m206382a().getValue())) {
            function0.invoke();
        } else {
            this.onTabChangedActionPostponedUntilTabLoaded = new Function0() { // from class: so2.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C69509e.m217048t4(function0);
                }
            };
        }
        m217052A4();
    }

    /* renamed from: s3 */
    public final void m217114s3(@NotNull FlightSearchFormFragment fragment) {
        FlightSearchFormFragment.DatePrefillImpression datePrefillImpression;
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ud1 ud1VarM217051A3 = m217051A3(fragment);
        this.flightTypeFragments.putIfAbsent(ud1VarM217051A3, fragment);
        if (this.mainFragment == null) {
            this.mainFragment = fragment;
            m217091V3();
        }
        m217059E3().m206418c(ud1VarM217051A3, fragment.m30915h());
        FlightSearchFormFragment.SearchFormAnalytics searchFormAnalytics = fragment.getSearchFormAnalytics();
        if (searchFormAnalytics != null && (datePrefillImpression = searchFormAnalytics.getDatePrefillImpression()) != null && (clientSideAnalytics = datePrefillImpression.getClientSideAnalytics()) != null) {
            m217064G4(clientSideAnalytics);
        }
        this.onTabChangedActionPostponedUntilTabLoaded.invoke();
        this.onTabChangedActionPostponedUntilTabLoaded = new Function0() { // from class: so2.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C69509e.m217047t3();
            }
        };
    }

    /* renamed from: v3 */
    public final FlightSRPParams m217115v3() {
        return new FlightSRPParams(m217055C3().m206382a().getValue(), m217117w3().m206365b().getValue().getIdentifier(), m217085R3().getAdults(), m217085R3().m206450b(), m217085R3().m206451c(), m217085R3().m206452d(), m217059E3().m206424j(), m217077N3().m206442a());
    }

    /* renamed from: v4 */
    public final void m217116v4() {
        this.fullScreenComponentState.setValue(EnumC62792f1.f250485f);
    }

    @NotNull
    /* renamed from: w3 */
    public final C65767a m217117w3() {
        C65767a c65767a = this.cabinClass;
        if (c65767a != null) {
            return c65767a;
        }
        Intrinsics.m123828w("cabinClass");
        return null;
    }

    /* renamed from: w4 */
    public final void m217118w4(@NotNull Function1<? super AbstractC62778b, Unit> formAction) {
        Intrinsics.checkNotNullParameter(formAction, "formAction");
        FlightSRPParams flightSRPParamsM217115v3 = m217115v3();
        if (Intrinsics.m123810e(this.cachedFlightSRPParams, flightSRPParamsM217115v3)) {
            return;
        }
        this.cachedFlightSRPParams = flightSRPParamsM217115v3;
        formAction.invoke(new AbstractC62778b.j(flightSRPParamsM217115v3, m217101f4()));
    }

    @NotNull
    /* renamed from: x3 */
    public final String m217119x3(int index) {
        LegState legState;
        FlightSearchFormFragment.Leg leg;
        FlightSearchFormFragment.Date date;
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerField;
        String errorMessage;
        if (m217055C3().m206382a().getValue() == ud1.f202149g && !m217059E3().m206416F(index)) {
            SnapshotStateList<LegState> snapshotStateListM206426l = m217059E3().m206426l();
            return (snapshotStateListM206426l == null || (legState = (LegState) CollectionsKt.m123365x0(snapshotStateListM206426l, index)) == null || (leg = legState.getLeg()) == null || (date = leg.getDate()) == null || (egdsSearchFormDatePickerField = date.getEgdsSearchFormDatePickerField()) == null || (errorMessage = egdsSearchFormDatePickerField.getErrorMessage()) == null) ? "" : errorMessage;
        }
        if (m217055C3().m206382a().getValue() == ud1.f202151i) {
            EGDSBasicCheckBoxFragment addHotel = m217077N3().m206444c().getValue().getAddHotel();
            if (C85879h.m269647S(addHotel != null ? addHotel.getState() : null)) {
                return m217079O3();
            }
        }
        return "";
    }

    /* renamed from: x4 */
    public final void m217120x4() {
        m217070J4();
        this.fullScreenComponentState.setValue(EnumC62792f1.f250483d);
    }

    @NotNull
    /* renamed from: y3 */
    public final String m217121y3() {
        FlightSearchFormFragment.ErrorSummary errorSummary;
        EGDSErrorSummaryFragment eGDSErrorSummaryFragment;
        EGDSErrorSummaryFragment.HeadingTemplate headingTemplate;
        EgdsLocalizedText egdsLocalizedText;
        EgdsCardinalLocalizedText egdsCardinalLocalizedText;
        List<EgdsCardinalLocalizedText.Template> listM88236e;
        CardinalTemplate cardinalTemplate;
        String template;
        String strM130407J;
        CardinalTemplate cardinalTemplate2;
        String template2;
        String strM130407J2;
        FlightSearchFormFragment flightSearchFormFragment = this.mainFragment;
        if (flightSearchFormFragment != null && (errorSummary = flightSearchFormFragment.getErrorSummary()) != null && (eGDSErrorSummaryFragment = errorSummary.getEGDSErrorSummaryFragment()) != null && (headingTemplate = eGDSErrorSummaryFragment.getHeadingTemplate()) != null && (egdsLocalizedText = headingTemplate.getEgdsLocalizedText()) != null && (egdsCardinalLocalizedText = egdsLocalizedText.getEgdsCardinalLocalizedText()) != null && (listM88236e = egdsCardinalLocalizedText.m88236e()) != null) {
            int iM217049u3 = m217049u3();
            if (iM217049u3 != 0) {
                Object obj = null;
                if (iM217049u3 != 1) {
                    Iterator<T> it = listM88236e.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((EgdsCardinalLocalizedText.Template) next).getCardinalTemplate().getCategory() == kr2.f194518h) {
                            obj = next;
                            break;
                        }
                    }
                    EgdsCardinalLocalizedText.Template template3 = (EgdsCardinalLocalizedText.Template) obj;
                    return (template3 == null || (cardinalTemplate2 = template3.getCardinalTemplate()) == null || (template2 = cardinalTemplate2.getTemplate()) == null || (strM130407J2 = C41405k.m130407J(template2, "${errorCount}", String.valueOf(iM217049u3), false, 4, null)) == null) ? "Please correct the ${errorCount} errors to continue" : strM130407J2;
                }
                Iterator<T> it4 = listM88236e.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    Object next2 = it4.next();
                    if (((EgdsCardinalLocalizedText.Template) next2).getCardinalTemplate().getCategory() == kr2.f194519i) {
                        obj = next2;
                        break;
                    }
                }
                EgdsCardinalLocalizedText.Template template4 = (EgdsCardinalLocalizedText.Template) obj;
                return (template4 == null || (cardinalTemplate = template4.getCardinalTemplate()) == null || (template = cardinalTemplate.getTemplate()) == null || (strM130407J = C41405k.m130407J(template, "${errorCount}", String.valueOf(iM217049u3), false, 4, null)) == null) ? "Please correct the error to continue" : strM130407J;
            }
            this.showErrorMessage.setValue(Boolean.FALSE);
            this.shouldTrackErrorSummaryNextTime = true;
        }
        return "";
    }

    /* renamed from: y4 */
    public final ud1 m217122y4(String id4) {
        return id4 == null ? ud1.f202151i : Intrinsics.m123810e(id4, "roundTripLeg") ? ud1.f202151i : Intrinsics.m123810e(id4, "onewayLeg") ? ud1.f202150h : ud1.f202149g;
    }

    @NotNull
    /* renamed from: z3 */
    public final List<String> m217123z3() {
        return this.features;
    }

    /* renamed from: z4 */
    public final void m217124z4() {
        this.fullScreenComponentState.setValue(EnumC62792f1.f250486g);
        this.showErrorMessage.setValue(Boolean.FALSE);
        this.fullScreenComponentConfig = new FullScreenComponentConfig(0, null, 3, null);
        this.tracking = null;
        this.flightTypeFragments.clear();
        this.mainFragment = null;
        this.shouldTrackErrorSummaryNextTime = true;
        this.isFirstLaunch.setValue(Boolean.TRUE);
    }
}
