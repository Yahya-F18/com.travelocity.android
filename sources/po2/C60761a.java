package po2;

import android.content.res.Resources;
import androidx.view.AbstractC4086d1;
import ap2.C5052g;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import ge.CardinalTemplate;
import ge.EgdsBasicOption;
import ge.EgdsBasicSelect;
import ge.EgdsButton;
import ge.EgdsCardinalLocalizedText;
import ge.EgdsLocalizedText;
import io.ably.lib.transport.Defaults;
import j10.EGDSDateRangePickerFragment;
import j10.EGDSOpenDatePickerActionFragment;
import j10.EgdsSearchFormDatePickerField;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import jc3.C36494c;
import ke.ClientSideAnalytics;
import ke.Date;
import kotlin.C53513x2;
import kotlin.C73823s;
import kotlin.C73824t;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.TypeaheadData;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import l10.ClientSideImpressionEventAnalyticsFragment;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSSearchFormButtonFragment;
import l10.EGDSSearchPlaybackFragment;
import l10.EGDSSubmitSearchFormActionFragment;
import ma.AbstractC46506w0;
import md0.CarSearchCriteriaInput;
import md0.ContextInput;
import md0.IdentityInput;
import md0.PrimaryCarCriteriaInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.kl0;
import md0.kr2;
import md0.zl2;
import n10.EgdsSearchFormLocationField;
import n10.OpenTypeaheadActionFragment;
import n10.SearchLocationFragment;
import n10.TypeaheadInfoFragment;
import oo2.AbstractC58143i;
import oo2.CarSearchParams;
import oo2.EnumC58150l0;
import org.jetbrains.annotations.NotNull;
import p689w1.C78665b;
import p689w1.EnumC78664a;
import q10.EGDSBasicCheckBoxFragment;
import q10.SearchFormClientSideAnalyticsFragment;
import re.EgdsOptionFragment;
import s72.C68042r;
import sb3.Option;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import w12.EnumC78671a;
import wo2.C80110b;
import x00.CarSearchFormDriverAgeCheckFragment;
import x00.CarsSearchFormFragment;
import x00.EGDSCheckBoxFragment;
import x00.EGDSNumberInputFieldFragment;

/* compiled from: CarsSearchFormViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010(\u001a\u0004\u0018\u00010'2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u0004\u0018\u00010'2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\b*\u0010)J\u000f\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\bH\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0004H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0004H\u0002¢\u0006\u0004\b:\u00106J'\u0010;\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\b¢\u0006\u0004\b@\u00104J\u0015\u0010D\u001a\u00020C2\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020.¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020\u0004¢\u0006\u0004\bH\u00106J\r\u0010I\u001a\u00020\b¢\u0006\u0004\bI\u00104J\r\u0010J\u001a\u00020.¢\u0006\u0004\bJ\u0010GJ\r\u0010K\u001a\u00020.¢\u0006\u0004\bK\u0010GJ\r\u0010L\u001a\u00020.¢\u0006\u0004\bL\u0010GJ\r\u0010M\u001a\u00020.¢\u0006\u0004\bM\u0010GJ\u0013\u0010N\u001a\b\u0012\u0004\u0012\u00020'0$¢\u0006\u0004\bN\u0010OJ\u0013\u0010P\u001a\b\u0012\u0004\u0012\u00020'0$¢\u0006\u0004\bP\u0010OJ\u0015\u0010R\u001a\u00020\b2\u0006\u0010Q\u001a\u00020'¢\u0006\u0004\bR\u0010SJ\u0015\u0010T\u001a\u00020\b2\u0006\u0010Q\u001a\u00020'¢\u0006\u0004\bT\u0010SJ\u0017\u0010V\u001a\u00020\b2\b\u0010U\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bV\u0010WJ\u0015\u0010Z\u001a\u00020\b2\u0006\u0010Y\u001a\u00020X¢\u0006\u0004\bZ\u0010[J\u0015\u0010^\u001a\u00020\b2\u0006\u0010]\u001a\u00020\\¢\u0006\u0004\b^\u0010_J\r\u0010`\u001a\u00020\b¢\u0006\u0004\b`\u00104J\r\u0010a\u001a\u00020\b¢\u0006\u0004\ba\u00104J\u0015\u0010c\u001a\u00020\b2\u0006\u0010b\u001a\u00020.¢\u0006\u0004\bc\u0010dJ\u000f\u0010f\u001a\u0004\u0018\u00010e¢\u0006\u0004\bf\u0010gJ\u000f\u0010i\u001a\u0004\u0018\u00010h¢\u0006\u0004\bi\u0010jJ\r\u0010k\u001a\u00020\b¢\u0006\u0004\bk\u00104J\r\u0010l\u001a\u00020\b¢\u0006\u0004\bl\u00104J\r\u0010m\u001a\u00020\b¢\u0006\u0004\bm\u00104J\r\u0010n\u001a\u00020\b¢\u0006\u0004\bn\u00104J\r\u0010o\u001a\u00020\b¢\u0006\u0004\bo\u00104J\r\u0010p\u001a\u00020\b¢\u0006\u0004\bp\u00104J\u0015\u0010q\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\bq\u0010rJ\r\u0010s\u001a\u00020\u0004¢\u0006\u0004\bs\u00106J!\u0010t\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\bt\u0010uJ\u0015\u0010w\u001a\u00020\u00042\u0006\u0010v\u001a\u000207¢\u0006\u0004\bw\u0010xJ\u000f\u0010z\u001a\u0004\u0018\u00010y¢\u0006\u0004\bz\u0010{J\u000f\u0010}\u001a\u0004\u0018\u00010|¢\u0006\u0004\b}\u0010~J\r\u0010\u007f\u001a\u00020\b¢\u0006\u0004\b\u007f\u00104J\u000f\u0010\u0080\u0001\u001a\u00020\b¢\u0006\u0005\b\u0080\u0001\u00104J\u000f\u0010\u0081\u0001\u001a\u00020\b¢\u0006\u0005\b\u0081\u0001\u00104J\u000f\u0010\u0082\u0001\u001a\u00020\b¢\u0006\u0005\b\u0082\u0001\u00104J\u0011\u0010\u0083\u0001\u001a\u0004\u0018\u00010.¢\u0006\u0005\b\u0083\u0001\u0010GJ\u0018\u0010\u0086\u0001\u001a\u00030\u0085\u0001*\u00030\u0084\u0001H\u0000¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R$\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0017\u0010\u0094\u0001\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001b\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0093\u0001R\u001b\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001b\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0098\u0001R\u001c\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001c\u0010¡\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010\u009e\u0001R#\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040¢\u00018\u0006¢\u0006\u0010\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001R%\u0010ª\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001070¢\u00018\u0006¢\u0006\u0010\n\u0006\b¨\u0001\u0010¤\u0001\u001a\u0006\b©\u0001\u0010¦\u0001R$\u0010®\u0001\u001a\n\u0012\u0005\u0012\u00030«\u00010¢\u00018\u0006¢\u0006\u0010\n\u0006\b¬\u0001\u0010¤\u0001\u001a\u0006\b\u00ad\u0001\u0010¦\u0001R#\u0010±\u0001\u001a\t\u0012\u0004\u0012\u00020X0¢\u00018\u0006¢\u0006\u0010\n\u0006\b¯\u0001\u0010¤\u0001\u001a\u0006\b°\u0001\u0010¦\u0001R#\u0010´\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040¢\u00018\u0006¢\u0006\u0010\n\u0006\b²\u0001\u0010¤\u0001\u001a\u0006\b³\u0001\u0010¦\u0001R%\u0010·\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00180¢\u00018\u0006¢\u0006\u0010\n\u0006\bµ\u0001\u0010¤\u0001\u001a\u0006\b¶\u0001\u0010¦\u0001R%\u0010º\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00180¢\u00018\u0006¢\u0006\u0010\n\u0006\b¸\u0001\u0010¤\u0001\u001a\u0006\b¹\u0001\u0010¦\u0001R&\u0010¾\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010»\u00010¢\u00018\u0006¢\u0006\u0010\n\u0006\b¼\u0001\u0010¤\u0001\u001a\u0006\b½\u0001\u0010¦\u0001R&\u0010Â\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¿\u00010¢\u00018\u0006¢\u0006\u0010\n\u0006\bÀ\u0001\u0010¤\u0001\u001a\u0006\bÁ\u0001\u0010¦\u0001R&\u0010Å\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¿\u00010¢\u00018\u0006¢\u0006\u0010\n\u0006\bÃ\u0001\u0010¤\u0001\u001a\u0006\bÄ\u0001\u0010¦\u0001R#\u0010È\u0001\u001a\t\u0012\u0004\u0012\u00020'0¢\u00018\u0006¢\u0006\u0010\n\u0006\bÆ\u0001\u0010¤\u0001\u001a\u0006\bÇ\u0001\u0010¦\u0001R#\u0010Ë\u0001\u001a\t\u0012\u0004\u0012\u00020'0¢\u00018\u0006¢\u0006\u0010\n\u0006\bÉ\u0001\u0010¤\u0001\u001a\u0006\bÊ\u0001\u0010¦\u0001R1\u0010Ð\u0001\u001a\u00020\u00042\u0007\u0010Ì\u0001\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0016\n\u0006\bÍ\u0001\u0010¤\u0001\u001a\u0005\bÎ\u0001\u00106\"\u0005\bÏ\u0001\u0010rR \u0010Ö\u0001\u001a\u00030Ñ\u00018\u0006X\u0086D¢\u0006\u0010\n\u0006\bÒ\u0001\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001R$\u0010Ú\u0001\u001a\n\u0012\u0005\u0012\u00030×\u00010¢\u00018\u0006¢\u0006\u0010\n\u0006\bØ\u0001\u0010¤\u0001\u001a\u0006\bÙ\u0001\u0010¦\u0001R \u0010Ü\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010|0¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010¤\u0001R\u0018\u0010à\u0001\u001a\u00030Ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R(\u0010æ\u0001\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bá\u0001\u0010â\u0001\u001a\u0005\bã\u0001\u00109\"\u0006\bä\u0001\u0010å\u0001¨\u0006ç\u0001"}, m122960d2 = {"Lpo2/a;", "Landroidx/lifecycle/d1;", "Ltz2/v;", "tracking", "", "supportPlayback", "Lkotlin/Function1;", "Loo2/i;", "", "formAction", "Landroid/content/res/Resources;", "resources", "Ltz2/o;", "experimentProvider", "<init>", "(Ltz2/v;ZLkotlin/jvm/functions/Function1;Landroid/content/res/Resources;Ltz2/o;)V", "Lmd0/fy;", "carsSearchCriteria", "p4", "(Lmd0/fy;)Z", "Lx00/e;", "fragment", "Z3", "(Lx00/e;)V", "Ln10/a;", "location", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "q3", "(Ln10/a;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "Lx00/s;", "y3", "(Lx00/e;)Lx00/s;", "isUKPOS", "useDynamicTime", "a4", "(ZZ)V", "", "Lge/v0$c;", UrlParamsAndKeys.optionsParam, "Lsb3/t;", "H3", "(Ljava/util/List;)Lsb3/t;", "T3", "Loo2/a;", "p3", "()Loo2/a;", "", "time", "Ljava/time/LocalTime;", "q4", "(Ljava/lang/String;)Ljava/time/LocalTime;", "G4", "()V", "d4", "()Z", "", "o3", "()I", "f4", "X3", "(Lx00/e;ZLmd0/fy;)V", "searchCriteriaInput", "Y3", "(Lmd0/fy;)V", "j4", "Lmd0/u40;", "contextInput", "Lfp2/m2;", "W3", "(Lmd0/u40;)Lfp2/m2;", "E3", "()Ljava/lang/String;", "b4", "A4", "t3", "v3", "J3", "B3", "O3", "()Ljava/util/List;", "D3", "selectedOption", "F4", "(Lsb3/t;)V", "E4", "selectedSuggestions", "H4", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;)V", "Loo2/l0;", "state", "k4", "(Loo2/l0;)V", "Lj10/q$b;", "datePicker", "C4", "(Lj10/q$b;)V", "i4", "h4", "string", "D4", "(Ljava/lang/String;)V", "Ll10/c0;", "S3", "()Ll10/c0;", "Lx00/a;", "w3", "()Lx00/a;", "w4", "s4", "z4", "t4", "u4", "v4", "o4", "(Z)V", "V3", "l4", "(Lkotlin/jvm/functions/Function1;)V", "siteId", "e4", "(I)Z", "Lge/m1;", "P3", "()Lge/m1;", "Ll10/v0;", "Q3", "()Ll10/v0;", "g4", "B4", "y4", "x4", "L3", "Ll10/v0$a;", "Lke/l;", "r4", "(Ll10/v0$a;)Lke/l;", "d", "Ltz2/v;", "e", "Z", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function1;", "g", "Landroid/content/res/Resources;", "h", "Ltz2/o;", "i", "Lx00/e;", "fallbackCarsSearchFragment", "j", "carsSearchForm", "k", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "pickUpLocation", "l", "dropOffLocation", "Lke/z;", "m", "Lke/z;", "pickUpDate", "n", "dropOffDate", "Ln0/i1;", "o", "Ln0/i1;", "c4", "()Ln0/i1;", "isFirstLaunch", "p", "u3", "driverAge", "Lw1/a;", "q", "x3", "driverAgeCheckboxState", "r", "F3", "fullScreenComponentState", "s", "U3", "showErrorMessage", "t", "K3", "pickUpLocationField", "u", "z3", "dropOffLocationField", "Lj10/f0;", Defaults.ABLY_VERSION_PARAM, "s3", "datePickerField", "Lge/v0;", "w", "N3", "pickUpTimeField", "x", "C3", "dropOffTimeField", "y", "M3", "pickUpTime", "z", "A3", "dropOffTime", "<set-?>", "A", "R3", "n4", "playbackFocusRequest", "", "B", "J", "r3", "()J", "compositionTime", "Lmd0/zl2;", "C", "I3", "pageLocation", "D", "playbackFragment", "Lap2/g;", "E", "Lap2/g;", "dateUtils", "F", "I", "G3", "m4", "(I)V", "measuredCollapsedPlaybackHeight", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: po2.a */
/* loaded from: classes2.dex */
public final class C60761a extends AbstractC4086d1 {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 playbackFocusRequest;

    /* renamed from: B, reason: from kotlin metadata */
    public final long compositionTime;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<zl2> pageLocation;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EGDSSearchPlaybackFragment> playbackFragment;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final C5052g dateUtils;

    /* renamed from: F, reason: from kotlin metadata */
    public int measuredCollapsedPlaybackHeight;

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC74590v tracking;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean supportPlayback;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public Function1<? super AbstractC58143i, Unit> formAction;

    /* renamed from: g, reason: from kotlin metadata */
    public Resources resources;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final CarsSearchFormFragment fallbackCarsSearchFragment;

    /* renamed from: j, reason: from kotlin metadata */
    public CarsSearchFormFragment carsSearchForm;

    /* renamed from: k, reason: from kotlin metadata */
    public SuggestionV4 pickUpLocation;

    /* renamed from: l, reason: from kotlin metadata */
    public SuggestionV4 dropOffLocation;

    /* renamed from: m, reason: from kotlin metadata */
    public Date pickUpDate;

    /* renamed from: n, reason: from kotlin metadata */
    public Date dropOffDate;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isFirstLaunch;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Integer> driverAge;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EnumC78664a> driverAgeCheckboxState;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EnumC58150l0> fullScreenComponentState;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> showErrorMessage;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EgdsSearchFormLocationField> pickUpLocationField;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EgdsSearchFormLocationField> dropOffLocationField;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EgdsSearchFormDatePickerField> datePickerField;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EgdsBasicSelect> pickUpTimeField;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EgdsBasicSelect> dropOffTimeField;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Option> pickUpTime;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Option> dropOffTime;

    /* compiled from: CarsSearchFormViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: po2.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f241730a;

        static {
            int[] iArr = new int[EnumC58150l0.values().length];
            try {
                iArr[EnumC58150l0.f231289d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC58150l0.f231290e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f241730a = iArr;
        }
    }

    public C60761a(InterfaceC74590v interfaceC74590v, boolean z14, @NotNull Function1<? super AbstractC58143i, Unit> formAction, Resources resources, @NotNull AbstractC74583o experimentProvider) {
        Intrinsics.checkNotNullParameter(formAction, "formAction");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        this.tracking = interfaceC74590v;
        this.supportPlayback = z14;
        this.formAction = formAction;
        this.resources = resources;
        this.experimentProvider = experimentProvider;
        this.fallbackCarsSearchFragment = C80110b.m253008c(C80110b.f330949a, false, 1, null);
        this.isFirstLaunch = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
        this.driverAge = C53513x2.m167685f(null, null, 2, null);
        this.driverAgeCheckboxState = C36494c.m109051b();
        this.fullScreenComponentState = C53513x2.m167685f(EnumC58150l0.f231292g, null, 2, null);
        Boolean bool = Boolean.FALSE;
        this.showErrorMessage = C53513x2.m167685f(bool, null, 2, null);
        this.pickUpLocationField = C53513x2.m167685f(null, null, 2, null);
        this.dropOffLocationField = C53513x2.m167685f(null, null, 2, null);
        this.datePickerField = C53513x2.m167685f(null, null, 2, null);
        this.pickUpTimeField = C53513x2.m167685f(null, null, 2, null);
        this.dropOffTimeField = C53513x2.m167685f(null, null, 2, null);
        this.pickUpTime = C53513x2.m167685f(new Option("", ""), null, 2, null);
        this.dropOffTime = C53513x2.m167685f(new Option("", ""), null, 2, null);
        this.playbackFocusRequest = C53513x2.m167685f(bool, null, 2, null);
        this.compositionTime = 500L;
        this.pageLocation = C53513x2.m167685f(zl2.f207716l, null, 2, null);
        this.playbackFragment = C53513x2.m167685f(null, null, 2, null);
        this.dateUtils = new C5052g();
    }

    /* renamed from: d4 */
    private final boolean m189638d4() {
        return m189686o3() == 0;
    }

    @NotNull
    /* renamed from: A3 */
    public final InterfaceC53449i1<Option> m189639A3() {
        return this.dropOffTime;
    }

    /* renamed from: A4 */
    public final void m189640A4() {
        CarsSearchFormFragment.ErrorSummary errorSummary;
        EGDSErrorSummaryFragment eGDSErrorSummaryFragment;
        EGDSErrorSummaryFragment.ImpressionAnalytics impressionAnalytics;
        ClientSideImpressionEventAnalyticsFragment clientSideImpressionEventAnalyticsFragment;
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            CarsSearchFormFragment carsSearchFormFragment = this.carsSearchForm;
            ClientSideAnalytics clientSideAnalyticsM232874f = null;
            if (carsSearchFormFragment != null && (errorSummary = carsSearchFormFragment.getErrorSummary()) != null && (eGDSErrorSummaryFragment = errorSummary.getEGDSErrorSummaryFragment()) != null && (impressionAnalytics = eGDSErrorSummaryFragment.getImpressionAnalytics()) != null && (clientSideImpressionEventAnalyticsFragment = impressionAnalytics.getClientSideImpressionEventAnalyticsFragment()) != null) {
                clientSideAnalyticsM232874f = C73824t.m232874f(clientSideImpressionEventAnalyticsFragment, null, 1, null);
            }
            C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM232874f);
        }
    }

    @NotNull
    /* renamed from: B3 */
    public final String m189641B3() {
        if (m189677f4()) {
            return "";
        }
        EgdsBasicSelect value = this.dropOffTimeField.getValue();
        String errorMessage = value != null ? value.getErrorMessage() : null;
        return errorMessage == null ? "" : errorMessage;
    }

    /* renamed from: B4 */
    public final void m189642B4() {
        m189685n4(true);
    }

    @NotNull
    /* renamed from: C3 */
    public final InterfaceC53449i1<EgdsBasicSelect> m189643C3() {
        return this.dropOffTimeField;
    }

    /* renamed from: C4 */
    public final void m189644C4(@NotNull EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
        EgdsSearchFormDatePickerField.Action action;
        EgdsSearchFormDatePickerField.Action action2;
        EGDSOpenDatePickerActionFragment eGDSOpenDatePickerActionFragment;
        EGDSDateRangePickerFragment.DateRangeFormat dateRangeFormat;
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate;
        Intrinsics.checkNotNullParameter(datePicker, "datePicker");
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment = datePicker.getEGDSDateRangePickerFragment();
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerFieldM107483b = null;
        actionM107497b = null;
        EgdsSearchFormDatePickerField.Action actionM107497b = null;
        this.pickUpDate = (eGDSDateRangePickerFragment == null || (selectedStartDate = eGDSDateRangePickerFragment.getSelectedStartDate()) == null) ? null : selectedStartDate.getDate();
        this.dropOffDate = (eGDSDateRangePickerFragment == null || (selectedEndDate = eGDSDateRangePickerFragment.getSelectedEndDate()) == null) ? null : selectedEndDate.getDate();
        InterfaceC53449i1<EgdsSearchFormDatePickerField> interfaceC53449i1 = this.datePickerField;
        EgdsSearchFormDatePickerField value = interfaceC53449i1.getValue();
        if (value != null) {
            String strM232863b = C73823s.f298277a.m232863b(this.pickUpDate, this.dropOffDate, eGDSDateRangePickerFragment != null ? eGDSDateRangePickerFragment.getDateFormat() : null, (eGDSDateRangePickerFragment == null || (dateRangeFormat = eGDSDateRangePickerFragment.getDateRangeFormat()) == null) ? null : dateRangeFormat.getTemplate());
            EgdsSearchFormDatePickerField value2 = this.datePickerField.getValue();
            if (value2 != null && (action = value2.getAction()) != null) {
                EgdsSearchFormDatePickerField value3 = this.datePickerField.getValue();
                actionM107497b = EgdsSearchFormDatePickerField.Action.m107497b(action, null, (value3 == null || (action2 = value3.getAction()) == null || (eGDSOpenDatePickerActionFragment = action2.getEGDSOpenDatePickerActionFragment()) == null) ? null : EGDSOpenDatePickerActionFragment.m107541b(eGDSOpenDatePickerActionFragment, null, null, datePicker, 3, null), 1, null);
            }
            egdsSearchFormDatePickerFieldM107483b = EgdsSearchFormDatePickerField.m107483b(value, actionM107497b, null, null, null, null, null, null, null, null, null, null, strM232863b, 2046, null);
        }
        interfaceC53449i1.setValue(egdsSearchFormDatePickerFieldM107483b);
    }

    @NotNull
    /* renamed from: D3 */
    public final List<Option> m189645D3() {
        EgdsBasicSelect value = this.dropOffTimeField.getValue();
        List<EgdsBasicSelect.Option> listM88343g = value != null ? value.m88343g() : null;
        ArrayList arrayList = new ArrayList();
        if (listM88343g != null) {
            int size = listM88343g.size();
            for (int i14 = 0; i14 < size; i14++) {
                EgdsBasicOption egdsBasicOption = listM88343g.get(i14).getEgdsBasicOption();
                String label = egdsBasicOption != null ? egdsBasicOption.getLabel() : null;
                EgdsBasicOption egdsBasicOption2 = listM88343g.get(i14).getEgdsBasicOption();
                String value2 = egdsBasicOption2 != null ? egdsBasicOption2.getValue() : null;
                if (label != null && value2 != null) {
                    arrayList.add(new Option(label, value2));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: D4 */
    public final void m189646D4(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.driverAge.setValue(StringsKt.toIntOrNull(string));
    }

    @NotNull
    /* renamed from: E3 */
    public final String m189647E3() {
        CarsSearchFormFragment.ErrorSummary errorSummary;
        EGDSErrorSummaryFragment eGDSErrorSummaryFragment;
        EGDSErrorSummaryFragment.HeadingTemplate headingTemplate;
        EgdsLocalizedText egdsLocalizedText;
        EgdsCardinalLocalizedText egdsCardinalLocalizedText;
        List<EgdsCardinalLocalizedText.Template> listM88236e;
        Object next;
        EGDSErrorSummaryFragment eGDSErrorSummaryFragment2;
        CardinalTemplate cardinalTemplate;
        String template;
        String strM130407J;
        Object next2;
        EGDSErrorSummaryFragment eGDSErrorSummaryFragment3;
        CardinalTemplate cardinalTemplate2;
        String template2;
        String strM130407J2;
        CarsSearchFormFragment carsSearchFormFragment = this.carsSearchForm;
        if (carsSearchFormFragment != null && (errorSummary = carsSearchFormFragment.getErrorSummary()) != null && (eGDSErrorSummaryFragment = errorSummary.getEGDSErrorSummaryFragment()) != null && (headingTemplate = eGDSErrorSummaryFragment.getHeadingTemplate()) != null && (egdsLocalizedText = headingTemplate.getEgdsLocalizedText()) != null && (egdsCardinalLocalizedText = egdsLocalizedText.getEgdsCardinalLocalizedText()) != null && (listM88236e = egdsCardinalLocalizedText.m88236e()) != null) {
            int iM189686o3 = m189686o3();
            if (iM189686o3 != 0) {
                String heading = null;
                if (iM189686o3 != 1) {
                    Iterator<T> it = listM88236e.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        if (((EgdsCardinalLocalizedText.Template) next2).getCardinalTemplate().getCategory() == kr2.f194518h) {
                            break;
                        }
                    }
                    EgdsCardinalLocalizedText.Template template3 = (EgdsCardinalLocalizedText.Template) next2;
                    if (template3 != null && (cardinalTemplate2 = template3.getCardinalTemplate()) != null && (template2 = cardinalTemplate2.getTemplate()) != null && (strM130407J2 = C41405k.m130407J(template2, "${errorCount}", String.valueOf(iM189686o3), false, 4, null)) != null) {
                        return strM130407J2;
                    }
                    CarsSearchFormFragment.ErrorSummary errorSummary2 = this.fallbackCarsSearchFragment.getErrorSummary();
                    if (errorSummary2 != null && (eGDSErrorSummaryFragment3 = errorSummary2.getEGDSErrorSummaryFragment()) != null) {
                        heading = eGDSErrorSummaryFragment3.getHeading();
                    }
                    return heading == null ? "" : heading;
                }
                Iterator<T> it4 = listM88236e.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                    if (((EgdsCardinalLocalizedText.Template) next).getCardinalTemplate().getCategory() == kr2.f194519i) {
                        break;
                    }
                }
                EgdsCardinalLocalizedText.Template template4 = (EgdsCardinalLocalizedText.Template) next;
                if (template4 != null && (cardinalTemplate = template4.getCardinalTemplate()) != null && (template = cardinalTemplate.getTemplate()) != null && (strM130407J = C41405k.m130407J(template, "${errorCount}", String.valueOf(iM189686o3), false, 4, null)) != null) {
                    return strM130407J;
                }
                CarsSearchFormFragment.ErrorSummary errorSummary3 = this.fallbackCarsSearchFragment.getErrorSummary();
                if (errorSummary3 != null && (eGDSErrorSummaryFragment2 = errorSummary3.getEGDSErrorSummaryFragment()) != null) {
                    heading = eGDSErrorSummaryFragment2.getHeading();
                }
                return heading == null ? "" : heading;
            }
            this.showErrorMessage.setValue(Boolean.FALSE);
        }
        return "";
    }

    /* renamed from: E4 */
    public final void m189648E4(@NotNull Option selectedOption) {
        Intrinsics.checkNotNullParameter(selectedOption, "selectedOption");
        this.dropOffTime.setValue(new Option(selectedOption.getLabel(), selectedOption.getIdentifier()));
    }

    @NotNull
    /* renamed from: F3 */
    public final InterfaceC53449i1<EnumC58150l0> m189649F3() {
        return this.fullScreenComponentState;
    }

    /* renamed from: F4 */
    public final void m189650F4(@NotNull Option selectedOption) {
        Intrinsics.checkNotNullParameter(selectedOption, "selectedOption");
        this.pickUpTime.setValue(new Option(selectedOption.getLabel(), selectedOption.getIdentifier()));
    }

    /* renamed from: G3, reason: from getter */
    public final int getMeasuredCollapsedPlaybackHeight() {
        return this.measuredCollapsedPlaybackHeight;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0120  */
    /* renamed from: G4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m189652G4() {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: po2.C60761a.m189652G4():void");
    }

    /* renamed from: H3 */
    public final Option m189653H3(List<EgdsBasicSelect.Option> options) {
        Object next;
        EgdsBasicOption egdsBasicOption;
        String strM23926e = this.dateUtils.m23926e();
        Iterator<T> it = options.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EgdsBasicOption egdsBasicOption2 = ((EgdsBasicSelect.Option) next).getEgdsBasicOption();
            if (Intrinsics.m123810e(egdsBasicOption2 != null ? egdsBasicOption2.getValue() : null, strM23926e)) {
                break;
            }
        }
        EgdsBasicSelect.Option option = (EgdsBasicSelect.Option) next;
        if (option == null || (egdsBasicOption = option.getEgdsBasicOption()) == null) {
            return null;
        }
        return new Option(egdsBasicOption.getLabel(), egdsBasicOption.getValue());
    }

    /* renamed from: H4 */
    public final void m189654H4(SuggestionV4 selectedSuggestions) {
        RegionNames regionNames;
        RegionNames regionNames2;
        EgdsSearchFormLocationField egdsSearchFormLocationFieldM167774b = null;
        EgdsSearchFormLocationField egdsSearchFormLocationFieldM167774b2 = null;
        String type = selectedSuggestions != null ? selectedSuggestions.getType() : null;
        SuggestionV4 suggestionV4Copy$default = (type == null || type.length() == 0) ? selectedSuggestions != null ? SuggestionV4.copy$default(selectedSuggestions, null, null, Constants.RAW_TEXT_SEARCH, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131067, null) : null : selectedSuggestions;
        int i14 = a.f241730a[this.fullScreenComponentState.getValue().ordinal()];
        if (i14 == 1) {
            this.pickUpLocation = suggestionV4Copy$default;
            InterfaceC53449i1<EgdsSearchFormLocationField> interfaceC53449i1 = this.pickUpLocationField;
            EgdsSearchFormLocationField value = interfaceC53449i1.getValue();
            if (value != null) {
                String primaryDisplayName = (suggestionV4Copy$default == null || (regionNames = suggestionV4Copy$default.getRegionNames()) == null) ? null : regionNames.getPrimaryDisplayName();
                egdsSearchFormLocationFieldM167774b = EgdsSearchFormLocationField.m167774b(value, null, null, null, null, null, null, null, null, null, null, null, null, null, suggestionV4Copy$default != null ? suggestionV4Copy$default.getGaiaId() : null, primaryDisplayName == null ? "" : primaryDisplayName, null, null, null, null, null, 1023999, null);
            }
            interfaceC53449i1.setValue(egdsSearchFormLocationFieldM167774b);
            return;
        }
        if (i14 != 2) {
            return;
        }
        this.dropOffLocation = suggestionV4Copy$default;
        InterfaceC53449i1<EgdsSearchFormLocationField> interfaceC53449i12 = this.dropOffLocationField;
        EgdsSearchFormLocationField value2 = interfaceC53449i12.getValue();
        if (value2 != null) {
            String primaryDisplayName2 = (suggestionV4Copy$default == null || (regionNames2 = suggestionV4Copy$default.getRegionNames()) == null) ? null : regionNames2.getPrimaryDisplayName();
            egdsSearchFormLocationFieldM167774b2 = EgdsSearchFormLocationField.m167774b(value2, null, null, null, null, null, null, null, null, null, null, null, null, null, suggestionV4Copy$default != null ? suggestionV4Copy$default.getGaiaId() : null, primaryDisplayName2 == null ? "" : primaryDisplayName2, null, null, null, null, null, 1023999, null);
        }
        interfaceC53449i12.setValue(egdsSearchFormLocationFieldM167774b2);
    }

    @NotNull
    /* renamed from: I3 */
    public final InterfaceC53449i1<zl2> m189655I3() {
        return this.pageLocation;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004e, code lost:
    
        if (r3.length() != 0) goto L30;
     */
    @org.jetbrains.annotations.NotNull
    /* renamed from: J3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m189656J3() {
        /*
            r4 = this;
            n0.i1<n10.a> r0 = r4.pickUpLocationField
            java.lang.Object r0 = r0.getValue()
            n10.a r0 = (n10.EgdsSearchFormLocationField) r0
            java.lang.String r1 = ""
            r2 = 0
            if (r0 == 0) goto L13
            java.lang.String r0 = r0.getErrorMessage()
            if (r0 != 0) goto L2a
        L13:
            x00.e r0 = r4.fallbackCarsSearchFragment
            x00.e$f r0 = r0.getPickUpLocation()
            if (r0 == 0) goto L26
            n10.a r0 = r0.getEgdsSearchFormLocationField()
            if (r0 == 0) goto L26
            java.lang.String r0 = r0.getErrorMessage()
            goto L27
        L26:
            r0 = r2
        L27:
            if (r0 != 0) goto L2a
            r0 = r1
        L2a:
            com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 r3 = r4.pickUpLocation
            if (r3 == 0) goto L52
            if (r3 == 0) goto L35
            java.lang.String r3 = r3.getGaiaId()
            goto L36
        L35:
            r3 = r2
        L36:
            if (r3 != 0) goto L51
            com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 r3 = r4.pickUpLocation
            if (r3 == 0) goto L47
            com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames r3 = r3.getRegionNames()
            if (r3 == 0) goto L47
            java.lang.String r3 = r3.getAnyDetailedRegionName()
            goto L48
        L47:
            r3 = r2
        L48:
            if (r3 == 0) goto L52
            int r3 = r3.length()
            if (r3 != 0) goto L51
            goto L52
        L51:
            return r1
        L52:
            n0.i1<n10.a> r4 = r4.pickUpLocationField
            java.lang.Object r4 = r4.getValue()
            n10.a r4 = (n10.EgdsSearchFormLocationField) r4
            if (r4 == 0) goto L97
            java.util.List r4 = r4.m167794u()
            if (r4 == 0) goto L97
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L68:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L80
            java.lang.Object r1 = r4.next()
            r3 = r1
            n10.a$i r3 = (n10.EgdsSearchFormLocationField.Validation) r3
            l10.o r3 = r3.getEGDSInputValidationFragment()
            l10.y r3 = r3.getEGDSRequiredInputValidationFragment()
            if (r3 == 0) goto L68
            r2 = r1
        L80:
            n10.a$i r2 = (n10.EgdsSearchFormLocationField.Validation) r2
            if (r2 == 0) goto L97
            l10.o r4 = r2.getEGDSInputValidationFragment()
            if (r4 == 0) goto L97
            l10.y r4 = r4.getEGDSRequiredInputValidationFragment()
            if (r4 == 0) goto L97
            java.lang.String r4 = r4.getErrorMessage()
            if (r4 == 0) goto L97
            return r4
        L97:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: po2.C60761a.m189656J3():java.lang.String");
    }

    @NotNull
    /* renamed from: K3 */
    public final InterfaceC53449i1<EgdsSearchFormLocationField> m189657K3() {
        return this.pickUpLocationField;
    }

    /* renamed from: L3 */
    public final String m189658L3() {
        EgdsSearchFormLocationField value = this.pickUpLocationField.getValue();
        if (value != null) {
            return value.getPlaceholder();
        }
        return null;
    }

    @NotNull
    /* renamed from: M3 */
    public final InterfaceC53449i1<Option> m189659M3() {
        return this.pickUpTime;
    }

    @NotNull
    /* renamed from: N3 */
    public final InterfaceC53449i1<EgdsBasicSelect> m189660N3() {
        return this.pickUpTimeField;
    }

    @NotNull
    /* renamed from: O3 */
    public final List<Option> m189661O3() {
        EgdsBasicSelect value = this.pickUpTimeField.getValue();
        List<EgdsBasicSelect.Option> listM88343g = value != null ? value.m88343g() : null;
        ArrayList arrayList = new ArrayList();
        if (listM88343g != null) {
            int size = listM88343g.size();
            for (int i14 = 0; i14 < size; i14++) {
                EgdsBasicOption egdsBasicOption = listM88343g.get(i14).getEgdsBasicOption();
                String label = egdsBasicOption != null ? egdsBasicOption.getLabel() : null;
                EgdsBasicOption egdsBasicOption2 = listM88343g.get(i14).getEgdsBasicOption();
                String value2 = egdsBasicOption2 != null ? egdsBasicOption2.getValue() : null;
                if (label != null && value2 != null) {
                    arrayList.add(new Option(label, value2));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: P3 */
    public final EgdsButton m189662P3() {
        CarsSearchFormFragment.Playback playback;
        EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment;
        EGDSSearchPlaybackFragment.HideButton hideButton;
        CarsSearchFormFragment carsSearchFormFragment = this.carsSearchForm;
        if (carsSearchFormFragment == null || (playback = carsSearchFormFragment.getPlayback()) == null || (eGDSSearchPlaybackFragment = playback.getEGDSSearchPlaybackFragment()) == null || (hideButton = eGDSSearchPlaybackFragment.getHideButton()) == null) {
            return null;
        }
        return hideButton.getEgdsButton();
    }

    /* renamed from: Q3 */
    public final EGDSSearchPlaybackFragment m189663Q3() {
        return this.playbackFragment.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: R3 */
    public final boolean m189664R3() {
        return ((Boolean) this.playbackFocusRequest.getValue()).booleanValue();
    }

    /* renamed from: S3 */
    public final EGDSSearchFormButtonFragment m189665S3() {
        CarsSearchFormFragment.Search search;
        CarsSearchFormFragment carsSearchFormFragment = this.carsSearchForm;
        if (carsSearchFormFragment == null || (search = carsSearchFormFragment.getSearch()) == null) {
            return null;
        }
        return search.getEGDSSearchFormButtonFragment();
    }

    /* renamed from: T3 */
    public final Option m189666T3(List<EgdsBasicSelect.Option> options) {
        Object next;
        EgdsBasicOption egdsBasicOption;
        Iterator<T> it = options.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EgdsBasicSelect.Option option = (EgdsBasicSelect.Option) next;
            EgdsBasicOption egdsBasicOption2 = option.getEgdsBasicOption();
            boolean z14 = false;
            if (egdsBasicOption2 != null ? Intrinsics.m123810e(egdsBasicOption2.getSelected(), Boolean.TRUE) : false) {
                EgdsBasicOption egdsBasicOption3 = option.getEgdsBasicOption();
                if ((egdsBasicOption3 != null ? egdsBasicOption3.getLabel() : null) != null) {
                    EgdsBasicOption egdsBasicOption4 = option.getEgdsBasicOption();
                    if ((egdsBasicOption4 != null ? egdsBasicOption4.getValue() : null) != null) {
                        z14 = true;
                    }
                }
            }
            if (z14) {
                break;
            }
        }
        EgdsBasicSelect.Option option2 = (EgdsBasicSelect.Option) next;
        if (option2 == null || (egdsBasicOption = option2.getEgdsBasicOption()) == null) {
            return null;
        }
        return new Option(egdsBasicOption.getLabel(), egdsBasicOption.getValue());
    }

    @NotNull
    /* renamed from: U3 */
    public final InterfaceC53449i1<Boolean> m189667U3() {
        return this.showErrorMessage;
    }

    /* renamed from: V3, reason: from getter */
    public final boolean getSupportPlayback() {
        return this.supportPlayback;
    }

    @NotNull
    /* renamed from: W3 */
    public final TypeaheadData m189669W3(@NotNull ContextInput contextInput) {
        EgdsSearchFormLocationField value;
        EgdsSearchFormLocationField.Action action;
        OpenTypeaheadActionFragment openTypeaheadActionFragment;
        OpenTypeaheadActionFragment.Info info;
        TypeaheadInfoFragment typeaheadInfoFragment;
        RegionNames regionNames;
        CarsSearchFormFragment.SearchLocation searchLocation;
        EgdsSearchFormLocationField value2;
        EgdsSearchFormLocationField.Action action2;
        OpenTypeaheadActionFragment openTypeaheadActionFragment2;
        OpenTypeaheadActionFragment.Info info2;
        EgdsSearchFormLocationField value3;
        AbstractC46506w0<String> abstractC46506w0M148364c;
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        IdentityInput identityInputM146515a = contextInput.m158964h().m146515a();
        EnumC58150l0 value4 = this.fullScreenComponentState.getValue();
        int[] iArr = a.f241730a;
        int i14 = iArr[value4.ordinal()];
        String primaryDisplayName = null;
        boolean isDestination = true;
        InterfaceC53449i1<EgdsSearchFormLocationField> interfaceC53449i1 = i14 != 1 ? i14 != 2 ? null : this.dropOffLocationField : this.pickUpLocationField;
        int i15 = iArr[this.fullScreenComponentState.getValue().ordinal()];
        SuggestionV4 suggestionV4 = i15 != 1 ? i15 != 2 ? null : this.dropOffLocation : this.pickUpLocation;
        String strM146515a = (identityInputM146515a == null || (abstractC46506w0M148364c = identityInputM146515a.m148364c()) == null) ? null : abstractC46506w0M148364c.m146515a();
        String str = strM146515a == null ? "" : strM146515a;
        String duaid = identityInputM146515a != null ? identityInputM146515a.getDuaid() : null;
        String str2 = duaid == null ? "" : duaid;
        int siteId = contextInput.getSiteId();
        String locale = contextInput.getLocale();
        String label = (interfaceC53449i1 == null || (value3 = interfaceC53449i1.getValue()) == null) ? null : value3.getLabel();
        String str3 = label == null ? "" : label;
        TypeaheadInfoFragment typeaheadInfoFragment2 = (interfaceC53449i1 == null || (value2 = interfaceC53449i1.getValue()) == null || (action2 = value2.getAction()) == null || (openTypeaheadActionFragment2 = action2.getOpenTypeaheadActionFragment()) == null || (info2 = openTypeaheadActionFragment2.getInfo()) == null) ? null : info2.getTypeaheadInfoFragment();
        CarsSearchFormFragment carsSearchFormFragment = this.carsSearchForm;
        SearchLocationFragment searchLocationFragment = (carsSearchFormFragment == null || (searchLocation = carsSearchFormFragment.getSearchLocation()) == null) ? null : searchLocation.getSearchLocationFragment();
        EgdsSearchFormLocationField value5 = interfaceC53449i1 != null ? interfaceC53449i1.getValue() : null;
        if (suggestionV4 != null && (regionNames = suggestionV4.getRegionNames()) != null) {
            primaryDisplayName = regionNames.getPrimaryDisplayName();
        }
        String str4 = primaryDisplayName == null ? "" : primaryDisplayName;
        if (interfaceC53449i1 != null && (value = interfaceC53449i1.getValue()) != null && (action = value.getAction()) != null && (openTypeaheadActionFragment = action.getOpenTypeaheadActionFragment()) != null && (info = openTypeaheadActionFragment.getInfo()) != null && (typeaheadInfoFragment = info.getTypeaheadInfoFragment()) != null) {
            isDestination = typeaheadInfoFragment.getIsDestination();
        }
        return new TypeaheadData(str, str2, siteId, locale, str3, str4, null, null, null, typeaheadInfoFragment2, searchLocationFragment, value5, false, null, false, false, null, null, null, null, isDestination, false, "MMM d", null, null, false, false, false, false, null, 1060106688, null);
    }

    /* renamed from: X3 */
    public final void m189670X3(@NotNull CarsSearchFormFragment fragment, boolean isUKPOS, CarSearchCriteriaInput carsSearchCriteria) {
        CarSearchFormDriverAgeCheckFragment.DriverAgeRequired driverAgeRequired;
        EGDSCheckBoxFragment eGDSCheckBoxFragment;
        EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment;
        CarSearchFormDriverAgeCheckFragment.DriverAge driverAge;
        EGDSNumberInputFieldFragment eGDSNumberInputFieldFragment;
        String value;
        EgdsSearchFormDatePickerField.Action action;
        EGDSOpenDatePickerActionFragment eGDSOpenDatePickerActionFragment;
        EGDSOpenDatePickerActionFragment.DatePicker datePicker;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.carsSearchForm = fragment;
        InterfaceC53449i1<EgdsSearchFormLocationField> interfaceC53449i1 = this.pickUpLocationField;
        CarsSearchFormFragment.PickUpLocation pickUpLocation = fragment.getPickUpLocation();
        interfaceC53449i1.setValue(pickUpLocation != null ? pickUpLocation.getEgdsSearchFormLocationField() : null);
        InterfaceC53449i1<EgdsSearchFormLocationField> interfaceC53449i12 = this.dropOffLocationField;
        CarsSearchFormFragment.DropOffLocation dropOffLocation = fragment.getDropOffLocation();
        interfaceC53449i12.setValue(dropOffLocation != null ? dropOffLocation.getEgdsSearchFormLocationField() : null);
        InterfaceC53449i1<EgdsSearchFormDatePickerField> interfaceC53449i13 = this.datePickerField;
        CarsSearchFormFragment.Dates dates = fragment.getDates();
        interfaceC53449i13.setValue(dates != null ? dates.getEgdsSearchFormDatePickerField() : null);
        InterfaceC53449i1<EgdsBasicSelect> interfaceC53449i14 = this.pickUpTimeField;
        CarsSearchFormFragment.PickUpTime pickUpTime = fragment.getPickUpTime();
        interfaceC53449i14.setValue(pickUpTime != null ? pickUpTime.getEgdsBasicSelect() : null);
        InterfaceC53449i1<EgdsBasicSelect> interfaceC53449i15 = this.dropOffTimeField;
        CarsSearchFormFragment.DropOffTime dropOffTime = fragment.getDropOffTime();
        interfaceC53449i15.setValue(dropOffTime != null ? dropOffTime.getEgdsBasicSelect() : null);
        EgdsSearchFormDatePickerField value2 = this.datePickerField.getValue();
        if (value2 != null && (action = value2.getAction()) != null && (eGDSOpenDatePickerActionFragment = action.getEGDSOpenDatePickerActionFragment()) != null && (datePicker = eGDSOpenDatePickerActionFragment.getDatePicker()) != null) {
            m189644C4(datePicker);
        }
        InterfaceC53449i1<Integer> interfaceC53449i16 = this.driverAge;
        CarSearchFormDriverAgeCheckFragment carSearchFormDriverAgeCheckFragmentM189702w3 = m189702w3();
        interfaceC53449i16.setValue((carSearchFormDriverAgeCheckFragmentM189702w3 == null || (driverAge = carSearchFormDriverAgeCheckFragmentM189702w3.getDriverAge()) == null || (eGDSNumberInputFieldFragment = driverAge.getEGDSNumberInputFieldFragment()) == null || (value = eGDSNumberInputFieldFragment.getValue()) == null) ? null : StringsKt.toIntOrNull(value));
        m189673a4(isUKPOS, m189689p4(carsSearchCriteria));
        InterfaceC53449i1<EnumC78664a> interfaceC53449i17 = this.driverAgeCheckboxState;
        CarSearchFormDriverAgeCheckFragment carSearchFormDriverAgeCheckFragmentM189702w32 = m189702w3();
        interfaceC53449i17.setValue(C78665b.m247018a(((carSearchFormDriverAgeCheckFragmentM189702w32 == null || (driverAgeRequired = carSearchFormDriverAgeCheckFragmentM189702w32.getDriverAgeRequired()) == null || (eGDSCheckBoxFragment = driverAgeRequired.getEGDSCheckBoxFragment()) == null || (eGDSBasicCheckBoxFragment = eGDSCheckBoxFragment.getEGDSBasicCheckBoxFragment()) == null) ? null : eGDSBasicCheckBoxFragment.getState()) == kl0.f194392g));
        InterfaceC53449i1<EGDSSearchPlaybackFragment> interfaceC53449i18 = this.playbackFragment;
        CarsSearchFormFragment.Playback playback = fragment.getPlayback();
        interfaceC53449i18.setValue(playback != null ? playback.getEGDSSearchPlaybackFragment() : null);
        m189672Z3(fragment);
        this.isFirstLaunch.setValue(Boolean.FALSE);
    }

    /* renamed from: Y3 */
    public final void m189671Y3(CarSearchCriteriaInput searchCriteriaInput) {
        AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0M150222b;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        Object next;
        String value;
        Integer intOrNull = null;
        if (searchCriteriaInput != null && (abstractC46506w0M150222b = searchCriteriaInput.m150222b()) != null && (shoppingSearchCriteriaInputM146515a = abstractC46506w0M150222b.m146515a()) != null && (abstractC46506w0M150482g = shoppingSearchCriteriaInputM146515a.m150482g()) != null && (listM146515a = abstractC46506w0M150482g.m146515a()) != null) {
            Iterator<T> it = listM146515a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.m123810e(((SelectedValueInput) next).getId(), "age")) {
                        break;
                    }
                }
            }
            SelectedValueInput selectedValueInput = (SelectedValueInput) next;
            if (selectedValueInput != null && (value = selectedValueInput.getValue()) != null) {
                intOrNull = StringsKt.toIntOrNull(value);
            }
        }
        this.driverAge.setValue(intOrNull);
        this.driverAgeCheckboxState.setValue(intOrNull != null ? EnumC78664a.On : EnumC78664a.Off);
    }

    /* renamed from: Z3 */
    public final void m189672Z3(CarsSearchFormFragment fragment) {
        m189682k4(EnumC58150l0.f231289d);
        CarsSearchFormFragment.PickUpLocation pickUpLocation = fragment.getPickUpLocation();
        SuggestionV4 suggestionV4M189690q3 = m189690q3(pickUpLocation != null ? pickUpLocation.getEgdsSearchFormLocationField() : null);
        CarsSearchFormFragment.DropOffLocation dropOffLocation = fragment.getDropOffLocation();
        SuggestionV4 suggestionV4M189690q32 = m189690q3(dropOffLocation != null ? dropOffLocation.getEgdsSearchFormLocationField() : null);
        m189654H4(suggestionV4M189690q3);
        m189682k4(EnumC58150l0.f231290e);
        m189654H4(Intrinsics.m123810e(suggestionV4M189690q3, suggestionV4M189690q32) ? null : suggestionV4M189690q32);
        m189682k4(EnumC58150l0.f231292g);
    }

    /* renamed from: a4 */
    public final void m189673a4(boolean isUKPOS, boolean useDynamicTime) {
        List<EgdsBasicSelect.Option> listM88343g;
        EgdsBasicSelect value;
        List<EgdsBasicSelect.Option> listM88343g2;
        Option optionM189653H3;
        Option optionM189653H32;
        EgdsOptionFragment egdsOptionFragmentM253020m = C80110b.f330949a.m253020m(isUKPOS);
        this.pickUpTime.setValue(new Option(egdsOptionFragmentM253020m.getLabel(), egdsOptionFragmentM253020m.getValue()));
        this.dropOffTime.setValue(new Option(egdsOptionFragmentM253020m.getLabel(), egdsOptionFragmentM253020m.getValue()));
        EgdsBasicSelect value2 = this.pickUpTimeField.getValue();
        if (value2 == null || (listM88343g = value2.m88343g()) == null || (value = this.dropOffTimeField.getValue()) == null || (listM88343g2 = value.m88343g()) == null) {
            return;
        }
        Option optionM189666T3 = m189666T3(listM88343g);
        Option optionM189666T32 = m189666T3(listM88343g2);
        if (useDynamicTime && (optionM189653H32 = m189653H3(listM88343g)) != null) {
            optionM189666T3 = optionM189653H32;
        }
        if (useDynamicTime && (optionM189653H3 = m189653H3(listM88343g2)) != null) {
            optionM189666T32 = optionM189653H3;
        }
        if (optionM189666T3 != null) {
            this.pickUpTime.setValue(optionM189666T3);
        }
        if (optionM189666T32 != null) {
            this.dropOffTime.setValue(optionM189666T32);
        }
    }

    /* renamed from: b4 */
    public final boolean m189674b4() {
        return this.experimentProvider.resolveExperimentAndLog(EnumC78671a.f322525i.getId()).isVariant1();
    }

    @NotNull
    /* renamed from: c4 */
    public final InterfaceC53449i1<Boolean> m189675c4() {
        return this.isFirstLaunch;
    }

    /* renamed from: e4 */
    public final boolean m189676e4(int siteId) {
        return C41063f.m123530q(3, 6, 8, 9, 11, 20, 63, 64, 65, 66, 67, 72, 73, 70406, 70472, 10122006).contains(Integer.valueOf(siteId));
    }

    /* renamed from: f4 */
    public final boolean m189677f4() {
        LocalDate localDateOf;
        Date date;
        LocalDate localDateOf2;
        Date date2 = this.pickUpDate;
        if (date2 == null || (localDateOf = LocalDate.of(date2.getYear(), date2.getMonth(), date2.getDay())) == null || (date = this.dropOffDate) == null || (localDateOf2 = LocalDate.of(date.getYear(), date.getMonth(), date.getDay())) == null) {
            return false;
        }
        return !LocalDateTime.of(localDateOf, m189691q4(this.pickUpTime.getValue().getIdentifier())).plusHours(2L).isAfter(LocalDateTime.of(localDateOf2, m189691q4(this.dropOffTime.getValue().getIdentifier())));
    }

    /* renamed from: g4 */
    public final void m189678g4() {
        m189685n4(false);
    }

    /* renamed from: h4 */
    public final void m189679h4() {
        m189652G4();
        if (this.supportPlayback) {
            m189680i4();
        }
    }

    /* renamed from: i4 */
    public final void m189680i4() {
        this.showErrorMessage.setValue(Boolean.TRUE);
        if (m189638d4()) {
            this.formAction.invoke(new AbstractC58143i.a(m189688p3()));
        }
    }

    /* renamed from: j4 */
    public final void m189681j4() {
        this.fullScreenComponentState.setValue(EnumC58150l0.f231292g);
        this.showErrorMessage.setValue(Boolean.FALSE);
        this.isFirstLaunch.setValue(Boolean.TRUE);
        this.tracking = null;
    }

    /* renamed from: k4 */
    public final void m189682k4(@NotNull EnumC58150l0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.fullScreenComponentState.setValue(state);
    }

    /* renamed from: l4 */
    public final void m189683l4(@NotNull Function1<? super AbstractC58143i, Unit> formAction) {
        Intrinsics.checkNotNullParameter(formAction, "formAction");
        this.formAction = formAction;
    }

    /* renamed from: m4 */
    public final void m189684m4(int i14) {
        this.measuredCollapsedPlaybackHeight = i14;
    }

    /* renamed from: n4 */
    public final void m189685n4(boolean z14) {
        this.playbackFocusRequest.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: o3 */
    public final int m189686o3() {
        int i14 = m189656J3().length() > 0 ? 1 : 0;
        if (m189641B3().length() > 0) {
            i14++;
        }
        if (m189700v3().length() > 0) {
            i14++;
        }
        if (i14 == 0) {
            this.showErrorMessage.setValue(Boolean.FALSE);
        }
        return i14;
    }

    /* renamed from: o4 */
    public final void m189687o4(boolean supportPlayback) {
        this.supportPlayback = supportPlayback;
    }

    /* renamed from: p3 */
    public final CarSearchParams m189688p3() {
        EgdsSearchFormDatePickerField.Action action;
        EGDSOpenDatePickerActionFragment eGDSOpenDatePickerActionFragment;
        EGDSOpenDatePickerActionFragment.DatePicker datePicker;
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment;
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate;
        EgdsSearchFormDatePickerField.Action action2;
        EGDSOpenDatePickerActionFragment eGDSOpenDatePickerActionFragment2;
        EGDSOpenDatePickerActionFragment.DatePicker datePicker2;
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment2;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate;
        EgdsSearchFormDatePickerField value = this.datePickerField.getValue();
        Date date = (value == null || (action2 = value.getAction()) == null || (eGDSOpenDatePickerActionFragment2 = action2.getEGDSOpenDatePickerActionFragment()) == null || (datePicker2 = eGDSOpenDatePickerActionFragment2.getDatePicker()) == null || (eGDSDateRangePickerFragment2 = datePicker2.getEGDSDateRangePickerFragment()) == null || (selectedStartDate = eGDSDateRangePickerFragment2.getSelectedStartDate()) == null) ? null : selectedStartDate.getDate();
        EgdsSearchFormDatePickerField value2 = this.datePickerField.getValue();
        Date date2 = (value2 == null || (action = value2.getAction()) == null || (eGDSOpenDatePickerActionFragment = action.getEGDSOpenDatePickerActionFragment()) == null || (datePicker = eGDSOpenDatePickerActionFragment.getDatePicker()) == null || (eGDSDateRangePickerFragment = datePicker.getEGDSDateRangePickerFragment()) == null || (selectedEndDate = eGDSDateRangePickerFragment.getSelectedEndDate()) == null) ? null : selectedEndDate.getDate();
        SuggestionV4 suggestionV4 = this.pickUpLocation;
        SuggestionV4 suggestionV42 = this.dropOffLocation;
        if (suggestionV42 == null) {
            suggestionV42 = suggestionV4;
        }
        return new CarSearchParams(suggestionV4, suggestionV42, date != null ? LocalDate.of(date.getYear(), date.getMonth(), date.getDay()) : null, date2 != null ? LocalDate.of(date2.getYear(), date2.getMonth(), date2.getDay()) : null, m189691q4(this.pickUpTime.getValue().getIdentifier()), m189691q4(this.dropOffTime.getValue().getIdentifier()), this.driverAgeCheckboxState.getValue() == EnumC78664a.On ? this.driverAge.getValue() : null);
    }

    /* renamed from: p4 */
    public final boolean m189689p4(CarSearchCriteriaInput carsSearchCriteria) {
        PrimaryCarCriteriaInput primary;
        return ((carsSearchCriteria == null || (primary = carsSearchCriteria.getPrimary()) == null) ? null : primary.getPickUpDateTime()) == null;
    }

    /* renamed from: q3 */
    public final SuggestionV4 m189690q3(EgdsSearchFormLocationField location) {
        String regionId = location != null ? location.getRegionId() : null;
        String value = location != null ? location.getValue() : null;
        String str = value == null ? "" : value;
        String value2 = location != null ? location.getValue() : null;
        return new SuggestionV4(regionId, null, "", null, new RegionNames(null, str, null, null, value2 == null ? "" : value2, null), null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, null, 122888, null);
    }

    /* renamed from: q4 */
    public final LocalTime m189691q4(String time) {
        LocalTime localTime = LocalTime.parse(time, DateTimeFormatter.ofPattern("hmma", Locale.ROOT));
        Intrinsics.checkNotNullExpressionValue(localTime, "parse(...)");
        return localTime;
    }

    /* renamed from: r3, reason: from getter */
    public final long getCompositionTime() {
        return this.compositionTime;
    }

    @NotNull
    /* renamed from: r4 */
    public final ClientSideAnalytics m189693r4(@NotNull EGDSSearchPlaybackFragment.Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "<this>");
        return new ClientSideAnalytics(analytics.getLinkName(), analytics.getReferrerId(), null);
    }

    @NotNull
    /* renamed from: s3 */
    public final InterfaceC53449i1<EgdsSearchFormDatePickerField> m189694s3() {
        return this.datePickerField;
    }

    /* renamed from: s4 */
    public final void m189695s4() {
        EgdsBasicSelect.ClickAnalytics clickAnalytics;
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            EgdsBasicSelect value = this.dropOffTimeField.getValue();
            C68042r.m213549l(interfaceC74590v, (value == null || (clickAnalytics = value.getClickAnalytics()) == null) ? null : clickAnalytics.getClientSideAnalytics());
        }
    }

    @NotNull
    /* renamed from: t3 */
    public final String m189696t3() {
        return "";
    }

    /* renamed from: t4 */
    public final void m189697t4() {
        InterfaceC74590v interfaceC74590v;
        EgdsSearchFormLocationField.ChangeAnalytics changeAnalytics;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        InterfaceC74590v interfaceC74590v2;
        EgdsSearchFormLocationField.ChangeAnalytics changeAnalytics2;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment2;
        ClientSideAnalytics clientSideAnalyticsM232872d = null;
        if (this.fullScreenComponentState.getValue() == EnumC58150l0.f231289d && (interfaceC74590v2 = this.tracking) != null) {
            EgdsSearchFormLocationField value = this.pickUpLocationField.getValue();
            C68042r.m213549l(interfaceC74590v2, (value == null || (changeAnalytics2 = value.getChangeAnalytics()) == null || (searchFormClientSideAnalyticsFragment2 = changeAnalytics2.getSearchFormClientSideAnalyticsFragment()) == null) ? null : C73824t.m232872d(searchFormClientSideAnalyticsFragment2));
        }
        if (this.fullScreenComponentState.getValue() != EnumC58150l0.f231290e || (interfaceC74590v = this.tracking) == null) {
            return;
        }
        EgdsSearchFormLocationField value2 = this.dropOffLocationField.getValue();
        if (value2 != null && (changeAnalytics = value2.getChangeAnalytics()) != null && (searchFormClientSideAnalyticsFragment = changeAnalytics.getSearchFormClientSideAnalyticsFragment()) != null) {
            clientSideAnalyticsM232872d = C73824t.m232872d(searchFormClientSideAnalyticsFragment);
        }
        C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM232872d);
    }

    @NotNull
    /* renamed from: u3 */
    public final InterfaceC53449i1<Integer> m189698u3() {
        return this.driverAge;
    }

    /* renamed from: u4 */
    public final void m189699u4() {
        InterfaceC74590v interfaceC74590v;
        EgdsSearchFormLocationField.CloseAnalytics closeAnalytics;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        InterfaceC74590v interfaceC74590v2;
        EgdsSearchFormLocationField.CloseAnalytics closeAnalytics2;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment2;
        ClientSideAnalytics clientSideAnalyticsM232872d = null;
        if (this.fullScreenComponentState.getValue() == EnumC58150l0.f231289d && (interfaceC74590v2 = this.tracking) != null) {
            EgdsSearchFormLocationField value = this.pickUpLocationField.getValue();
            C68042r.m213549l(interfaceC74590v2, (value == null || (closeAnalytics2 = value.getCloseAnalytics()) == null || (searchFormClientSideAnalyticsFragment2 = closeAnalytics2.getSearchFormClientSideAnalyticsFragment()) == null) ? null : C73824t.m232872d(searchFormClientSideAnalyticsFragment2));
        }
        if (this.fullScreenComponentState.getValue() != EnumC58150l0.f231290e || (interfaceC74590v = this.tracking) == null) {
            return;
        }
        EgdsSearchFormLocationField value2 = this.dropOffLocationField.getValue();
        if (value2 != null && (closeAnalytics = value2.getCloseAnalytics()) != null && (searchFormClientSideAnalyticsFragment = closeAnalytics.getSearchFormClientSideAnalyticsFragment()) != null) {
            clientSideAnalyticsM232872d = C73824t.m232872d(searchFormClientSideAnalyticsFragment);
        }
        C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM232872d);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0063  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m189700v3() {
        /*
            r7 = this;
            n0.i1<w1.a> r0 = r7.driverAgeCheckboxState
            java.lang.Object r0 = r0.getValue()
            w1.a r1 = p689w1.EnumC78664a.Off
            java.lang.String r2 = ""
            if (r0 != r1) goto Ld
            return r2
        Ld:
            x00.e r0 = r7.carsSearchForm
            x00.s r0 = r7.m189706y3(r0)
            r1 = 0
            if (r0 == 0) goto L1c
            java.lang.String r3 = r0.getErrorMessage()
            if (r3 != 0) goto L2d
        L1c:
            x00.e r3 = r7.fallbackCarsSearchFragment
            x00.s r3 = r7.m189706y3(r3)
            if (r3 == 0) goto L29
            java.lang.String r3 = r3.getErrorMessage()
            goto L2a
        L29:
            r3 = r1
        L2a:
            if (r3 != 0) goto L2d
            r3 = r2
        L2d:
            if (r0 == 0) goto L63
            java.util.List r4 = r0.m256916k()
            if (r4 == 0) goto L63
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L3b:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L53
            java.lang.Object r5 = r4.next()
            r6 = r5
            x00.s$a r6 = (x00.EGDSNumberInputFieldFragment.Validation) r6
            l10.o r6 = r6.getEGDSInputValidationFragment()
            l10.w r6 = r6.getEGDSRangeInputValidationFragment()
            if (r6 == 0) goto L3b
            goto L54
        L53:
            r5 = r1
        L54:
            x00.s$a r5 = (x00.EGDSNumberInputFieldFragment.Validation) r5
            if (r5 == 0) goto L63
            l10.o r4 = r5.getEGDSInputValidationFragment()
            if (r4 == 0) goto L63
            l10.w r4 = r4.getEGDSRangeInputValidationFragment()
            goto L64
        L63:
            r4 = r1
        L64:
            n0.i1<java.lang.Integer> r7 = r7.driverAge
            java.lang.Object r7 = r7.getValue()
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 != 0) goto Lac
            if (r0 == 0) goto Lab
            java.util.List r7 = r0.m256916k()
            if (r7 == 0) goto Lab
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L7c:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L94
            java.lang.Object r0 = r7.next()
            r2 = r0
            x00.s$a r2 = (x00.EGDSNumberInputFieldFragment.Validation) r2
            l10.o r2 = r2.getEGDSInputValidationFragment()
            l10.y r2 = r2.getEGDSRequiredInputValidationFragment()
            if (r2 == 0) goto L7c
            r1 = r0
        L94:
            x00.s$a r1 = (x00.EGDSNumberInputFieldFragment.Validation) r1
            if (r1 == 0) goto Lab
            l10.o r7 = r1.getEGDSInputValidationFragment()
            if (r7 == 0) goto Lab
            l10.y r7 = r7.getEGDSRequiredInputValidationFragment()
            if (r7 == 0) goto Lab
            java.lang.String r7 = r7.getErrorMessage()
            if (r7 == 0) goto Lab
            return r7
        Lab:
            return r3
        Lac:
            if (r4 == 0) goto Lc7
            int r0 = r7.intValue()
            int r1 = r4.getMin()
            if (r0 < r1) goto Lc2
            int r7 = r7.intValue()
            int r0 = r4.getMax()
            if (r7 <= r0) goto Lc7
        Lc2:
            java.lang.String r7 = r4.getErrorMessage()
            return r7
        Lc7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: po2.C60761a.m189700v3():java.lang.String");
    }

    /* renamed from: v4 */
    public final void m189701v4() {
        InterfaceC74590v interfaceC74590v;
        EgdsSearchFormLocationField.Action action;
        OpenTypeaheadActionFragment openTypeaheadActionFragment;
        OpenTypeaheadActionFragment.Analytics analytics;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        InterfaceC74590v interfaceC74590v2;
        EgdsSearchFormLocationField.Action action2;
        OpenTypeaheadActionFragment openTypeaheadActionFragment2;
        OpenTypeaheadActionFragment.Analytics analytics2;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment2;
        ClientSideAnalytics clientSideAnalyticsM232872d = null;
        if (this.fullScreenComponentState.getValue() == EnumC58150l0.f231289d && (interfaceC74590v2 = this.tracking) != null) {
            EgdsSearchFormLocationField value = this.pickUpLocationField.getValue();
            C68042r.m213549l(interfaceC74590v2, (value == null || (action2 = value.getAction()) == null || (openTypeaheadActionFragment2 = action2.getOpenTypeaheadActionFragment()) == null || (analytics2 = openTypeaheadActionFragment2.getAnalytics()) == null || (searchFormClientSideAnalyticsFragment2 = analytics2.getSearchFormClientSideAnalyticsFragment()) == null) ? null : C73824t.m232872d(searchFormClientSideAnalyticsFragment2));
        }
        if (this.fullScreenComponentState.getValue() != EnumC58150l0.f231290e || (interfaceC74590v = this.tracking) == null) {
            return;
        }
        EgdsSearchFormLocationField value2 = this.dropOffLocationField.getValue();
        if (value2 != null && (action = value2.getAction()) != null && (openTypeaheadActionFragment = action.getOpenTypeaheadActionFragment()) != null && (analytics = openTypeaheadActionFragment.getAnalytics()) != null && (searchFormClientSideAnalyticsFragment = analytics.getSearchFormClientSideAnalyticsFragment()) != null) {
            clientSideAnalyticsM232872d = C73824t.m232872d(searchFormClientSideAnalyticsFragment);
        }
        C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM232872d);
    }

    /* renamed from: w3 */
    public final CarSearchFormDriverAgeCheckFragment m189702w3() {
        CarsSearchFormFragment.DriverAgeCheck driverAgeCheck;
        CarsSearchFormFragment carsSearchFormFragment = this.carsSearchForm;
        if (carsSearchFormFragment == null || (driverAgeCheck = carsSearchFormFragment.getDriverAgeCheck()) == null) {
            return null;
        }
        return driverAgeCheck.getCarSearchFormDriverAgeCheckFragment();
    }

    /* renamed from: w4 */
    public final void m189703w4() {
        EgdsBasicSelect.ClickAnalytics clickAnalytics;
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            EgdsBasicSelect value = this.pickUpTimeField.getValue();
            C68042r.m213549l(interfaceC74590v, (value == null || (clickAnalytics = value.getClickAnalytics()) == null) ? null : clickAnalytics.getClientSideAnalytics());
        }
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC53449i1<EnumC78664a> m189704x3() {
        return this.driverAgeCheckboxState;
    }

    /* renamed from: x4 */
    public final void m189705x4() {
        EGDSSearchPlaybackFragment.HideButton hideButton;
        EgdsButton egdsButton;
        EgdsButton.Analytics analytics;
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            EGDSSearchPlaybackFragment value = this.playbackFragment.getValue();
            C68042r.m213549l(interfaceC74590v, (value == null || (hideButton = value.getHideButton()) == null || (egdsButton = hideButton.getEgdsButton()) == null || (analytics = egdsButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
        }
    }

    /* renamed from: y3 */
    public final EGDSNumberInputFieldFragment m189706y3(CarsSearchFormFragment fragment) {
        CarsSearchFormFragment.DriverAgeCheck driverAgeCheck;
        CarSearchFormDriverAgeCheckFragment carSearchFormDriverAgeCheckFragment;
        CarSearchFormDriverAgeCheckFragment.DriverAge driverAge;
        if (fragment == null || (driverAgeCheck = fragment.getDriverAgeCheck()) == null || (carSearchFormDriverAgeCheckFragment = driverAgeCheck.getCarSearchFormDriverAgeCheckFragment()) == null || (driverAge = carSearchFormDriverAgeCheckFragment.getDriverAge()) == null) {
            return null;
        }
        return driverAge.getEGDSNumberInputFieldFragment();
    }

    /* renamed from: y4 */
    public final void m189707y4() {
        EGDSSearchPlaybackFragment.ShowAction showAction;
        EGDSSearchPlaybackFragment.OnEGDSShowSearchFormAction onEGDSShowSearchFormAction;
        EGDSSearchPlaybackFragment.Analytics analytics;
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            EGDSSearchPlaybackFragment value = this.playbackFragment.getValue();
            C68042r.m213549l(interfaceC74590v, (value == null || (showAction = value.getShowAction()) == null || (onEGDSShowSearchFormAction = showAction.getOnEGDSShowSearchFormAction()) == null || (analytics = onEGDSShowSearchFormAction.getAnalytics()) == null) ? null : m189693r4(analytics));
        }
    }

    @NotNull
    /* renamed from: z3 */
    public final InterfaceC53449i1<EgdsSearchFormLocationField> m189708z3() {
        return this.dropOffLocationField;
    }

    /* renamed from: z4 */
    public final void m189709z4() {
        EGDSSearchFormButtonFragment.OnClick onClick;
        EGDSSubmitSearchFormActionFragment eGDSSubmitSearchFormActionFragment;
        EGDSSubmitSearchFormActionFragment.Analytics analytics;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            EGDSSearchFormButtonFragment eGDSSearchFormButtonFragmentM189665S3 = m189665S3();
            C68042r.m213549l(interfaceC74590v, (eGDSSearchFormButtonFragmentM189665S3 == null || (onClick = eGDSSearchFormButtonFragmentM189665S3.getOnClick()) == null || (eGDSSubmitSearchFormActionFragment = onClick.getEGDSSubmitSearchFormActionFragment()) == null || (analytics = eGDSSubmitSearchFormActionFragment.getAnalytics()) == null || (searchFormClientSideAnalyticsFragment = analytics.getSearchFormClientSideAnalyticsFragment()) == null) ? null : C73824t.m232872d(searchFormClientSideAnalyticsFragment));
        }
    }
}
