package or2;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import ar2.AbstractC5120c;
import ar2.C5118a;
import ar2.InterfaceC5119b;
import ar2.OptionSelection;
import ar2.RangeSelection;
import ar2.RangeTextSelection;
import ar2.SelectedFiltersSelection;
import ar2.StepInputSelection;
import ar2.TextInputSelection;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cr2.C20540b;
import cr2.C20541c;
import cr2.C20542d;
import cr2.C20543e;
import cr2.C20550l;
import cr2.C20551m;
import cr2.C20552n;
import cr2.C20553o;
import cr2.C20554p;
import cr2.C20555q;
import cr2.C20556r;
import cr2.C20557s;
import du3.C23268a;
import ge.EgdsBasicTriggerPill;
import ge.EgdsPill;
import ge.EgdsPillCommonFields;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.C32769a;
import kotlin.C32861s1;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.C41077t;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import ma.InterfaceC46510y0;
import md0.DestinationInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.RangeValueInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.dl3;
import or2.AbstractC58275a;
import or2.AbstractC58284j;
import org.jetbrains.annotations.NotNull;
import p254fz.PropertySearchResultCountQuery;
import p325iv.PropertySearchUniversalFiltersQuery;
import p813zj.QuickAccessFiltersOnShoppingSortAndFilters;
import p813zj.ShoppingDropdownField;
import p813zj.ShoppingMultiSelectionField;
import p813zj.ShoppingMultiSelectionStackedTileField;
import p813zj.ShoppingMultiSelectionTileField;
import p813zj.ShoppingMutexField;
import p813zj.ShoppingMutexFieldOption;
import p813zj.ShoppingQuickAccessFilterFields;
import p813zj.ShoppingRangeField;
import p813zj.ShoppingRangeFilterOption;
import p813zj.ShoppingRangeTextFilterOption;
import p813zj.ShoppingRangeTextInputField;
import p813zj.ShoppingSelectableFilterOption;
import p813zj.ShoppingSelectedFiltersField;
import p813zj.ShoppingSelectionField;
import p813zj.ShoppingSortAndFilterField;
import p813zj.ShoppingSortAndFilterFooter;
import p813zj.ShoppingSortAndFilterQuickFilter;
import p813zj.ShoppingSortAndFilterSection;
import p813zj.ShoppingSortAndFilters;
import p813zj.ShoppingStepInputField;
import p813zj.ShoppingTextInputField;
import p813zj.UiToolbar;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import xv3.AbstractC84087k0;
import xv3.C84078i;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: SortAndFilterViewModel.kt */
@Metadata(m122959d1 = {"\u0000º\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000 Ù\u00012\u00020\u0001:\u0002Ú\u0001B\u00ad\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\u000f*\b\u0012\u0004\u0012\u00020!0\u0002H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u00020\u000f*\b\u0012\u0004\u0012\u00020!0\u0002H\u0002¢\u0006\u0004\b$\u0010#J#\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b%\u0010&J!\u0010(\u001a\u00020'2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b(\u0010)Jc\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u00022\u0018\u0010+\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00020*2\u0018\u0010,\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00020*2\u0018\u0010-\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00020*H\u0002¢\u0006\u0004\b/\u00100J\u0087\u0001\u00106\u001a\b\u0012\u0004\u0012\u0002050\u00022$\u00102\u001a \u0012\u0004\u0012\u00020\u0017\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015010\u00020*2$\u00103\u001a \u0012\u0004\u0012\u00020\u0017\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015010\u00020*2$\u00104\u001a \u0012\u0004\u0012\u00020\u0017\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015010\u00020*H\u0002¢\u0006\u0004\b6\u00100J\u0015\u00108\u001a\b\u0012\u0004\u0012\u0002070\u0002H\u0002¢\u0006\u0004\b8\u00109J%\u0010?\u001a\u00020>2\u0006\u0010;\u001a\u00020:2\f\u0010=\u001a\b\u0012\u0004\u0012\u0002070<H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020EH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020HH\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020KH\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020NH\u0002¢\u0006\u0004\bO\u0010PJ.\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010Q\u001a\u00020!H\u0082@¢\u0006\u0004\bR\u0010SJ\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010U\u001a\u00020TH\u0002¢\u0006\u0004\bV\u0010WJ\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010U\u001a\u00020XH\u0002¢\u0006\u0004\bY\u0010ZJ\u001f\u0010]\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\\\u001a\u00020[H\u0002¢\u0006\u0004\b]\u0010^J,\u0010a\u001a\b\u0012\u0004\u0012\u00020_0\u00022\f\u0010`\u001a\b\u0012\u0004\u0012\u00020_0\u00022\u0006\u0010Q\u001a\u00020!H\u0082@¢\u0006\u0004\ba\u0010SJ\u001f\u0010d\u001a\u00020b2\u0006\u0010c\u001a\u00020b2\u0006\u0010Q\u001a\u00020!H\u0002¢\u0006\u0004\bd\u0010eJ\u001f\u0010f\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\u0006\u0010Q\u001a\u00020!H\u0002¢\u0006\u0004\bf\u0010gJ%\u0010h\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\u00022\f\u0010=\u001a\b\u0012\u0004\u0012\u0002070\u0002H\u0002¢\u0006\u0004\bh\u0010&J%\u0010i\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010\u00022\f\u0010=\u001a\b\u0012\u0004\u0012\u0002070\u0002H\u0002¢\u0006\u0004\bi\u0010&J\r\u0010j\u001a\u00020\u000f¢\u0006\u0004\bj\u0010kJ\r\u0010l\u001a\u00020\u000f¢\u0006\u0004\bl\u0010kJ\r\u0010m\u001a\u00020\u000f¢\u0006\u0004\bm\u0010kJ\r\u0010n\u001a\u00020\u000f¢\u0006\u0004\bn\u0010kJ\r\u0010o\u001a\u00020\u000f¢\u0006\u0004\bo\u0010kJ\r\u0010q\u001a\u00020p¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\bs\u0010tJ#\u0010w\u001a\u00020>2\b\b\u0002\u0010u\u001a\u00020\u000f2\b\b\u0002\u0010v\u001a\u00020\u000fH\u0000¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00020\u000fH\u0001¢\u0006\u0004\by\u0010kJ\u0019\u0010{\u001a\u00020>2\b\u0010z\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b{\u0010|J\u001a\u0010\u007f\u001a\u00020>2\b\u0010~\u001a\u0004\u0018\u00010}H\u0000¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001c\u0010\u0081\u0001\u001a\u00020>2\b\u0010~\u001a\u0004\u0018\u00010}H\u0000¢\u0006\u0006\b\u0081\u0001\u0010\u0080\u0001J\u0011\u0010\u0082\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u0082\u0001\u0010kJ\u000f\u0010\u0083\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u0083\u0001\u0010kR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0016\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0016\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0016\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008d\u0001R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u008d\u0001R\u0016\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008d\u0001R\u0016\u0010\u0014\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u008d\u0001R\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\u000f\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0005\b\u0098\u0001\u0010tR\u0016\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R \u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R \u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R%\u0010¦\u0001\u001a\b\u0012\u0004\u0012\u0002070\u00028BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0005\b¥\u0001\u00109R\u001f\u0010¨\u0001\u001a\b\u0012\u0004\u0012\u0002070\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010\u0085\u0001R\u001f\u0010\u00ad\u0001\u001a\n\u0012\u0005\u0012\u00030ª\u00010©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R%\u0010²\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\t0¯\u00010®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u001e\u0010´\u0001\u001a\t\u0012\u0004\u0012\u00020\t0®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010±\u0001R-\u0010º\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\t0¯\u00010µ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001R&\u0010½\u0001\u001a\t\u0012\u0004\u0012\u00020\t0µ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b»\u0001\u0010·\u0001\u001a\u0006\b¼\u0001\u0010¹\u0001R'\u0010Ã\u0001\u001a\n\u0012\u0005\u0012\u00030ª\u00010¾\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001R\u001c\u0010Ç\u0001\u001a\u0005\u0018\u00010Ä\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u001f\u0010É\u0001\u001a\b\u0012\u0004\u0012\u00020!0\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010\u0085\u0001R\u001e\u0010Ë\u0001\u001a\t\u0012\u0004\u0012\u00020\u000f0©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010¬\u0001R&\u0010Î\u0001\u001a\t\u0012\u0004\u0012\u00020'0¾\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÌ\u0001\u0010À\u0001\u001a\u0006\bÍ\u0001\u0010Â\u0001R\u0019\u0010Ð\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010\u008d\u0001R,\u0010Ö\u0001\u001a\u000f\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020>0Ñ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÒ\u0001\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001R\u001b\u0010Ø\u0001\u001a\t\u0012\u0004\u0012\u00020\u000f0¾\u00018F¢\u0006\b\u001a\u0006\b×\u0001\u0010Â\u0001¨\u0006Û\u0001"}, m122960d2 = {"Lor2/h;", "Landroidx/lifecycle/d1;", "", "Lzj/pa;", "sections", "Lzj/fd;", "toolbar", "Lzj/fa;", "bottomBar", "Lmd0/ge3;", "searchCriteria", "Ltz2/v;", "tracking", "Lxv3/k0;", "defaultDispatcher", "", "isDynamicFooterEnabled", "isFacetCountEnabled", "isModalResultCountEnabled", "isModalRefreshEnabled", "isFooterProviderAvailable", "", "quickFilterIndex", "", "quickFilterId", "Ltz2/o;", "experimentProvider", "Lmd0/w23;", "propertySearchCriteriaInput", "Lmd0/ty2;", "productShoppingCriteriaInput", "<init>", "(Ljava/util/List;Lzj/fd;Lzj/fa;Lmd0/ge3;Ltz2/v;Lxv3/k0;ZZZZZLjava/lang/Integer;Ljava/lang/String;Ltz2/o;Lmd0/w23;Lmd0/ty2;)V", "Lar2/b;", "f4", "(Ljava/util/List;)Z", "g4", "j4", "(Ljava/util/List;)Ljava/util/List;", "Lor2/b;", "i4", "(Lzj/fa;Ljava/lang/Integer;)Lor2/b;", "", "mappedOriginalSelections", "mappedInitialSelections", "mappedNewSelections", "Lmd0/t93;", "z4", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)Ljava/util/List;", "Lkotlin/Pair;", "mappedOriginalRanges", "mappedInitialRanges", "mappedNewRanges", "Lmd0/i43;", "y4", "Lar2/c;", "b4", "()Ljava/util/List;", "Lzj/da;", "field", "", "selections", "", "c4", "(Lzj/da;Ljava/util/List;)V", "Lzj/g7;", "option", "r4", "(Lzj/g7;)Z", "Lzj/e6;", "s4", "(Lzj/e6;)Z", "Lzj/o6;", "v4", "(Lzj/o6;)Z", "Lzj/wb;", "u4", "(Lzj/wb;)Z", "Lzj/pb;", "t4", "(Lzj/pb;)Z", "action", "I4", "(Ljava/util/List;Lar2/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzj/cb;", "shoppingSortAndFilters", "Q3", "(Lzj/cb;)Ljava/util/List;", "Lfz/b$f;", "P3", "(Lfz/b$f;)Ljava/util/List;", "Lzj/v3;", "quickAccessFiltersOnShoppingSortAndFilters", "R3", "(Lzj/v3;)Ljava/util/List;", "Lzj/pa$a;", "fields", "F4", "Lzj/o5;", "shoppingMutexField", "G4", "(Lzj/o5;Lar2/b;)Lzj/o5;", "M4", "(Lzj/da;Lar2/b;)Lzj/da;", "x4", "w4", "m4", "()Z", "q4", "p4", "A4", "B4", "Lmd0/af0;", "T3", "()Lmd0/af0;", "k4", "()Ljava/lang/String;", "isFooterUpdate", "clearAiSearchInput", "K4", "(ZZ)V", "l4", "sortAndFilterFooter", "E4", "(Lzj/fa;)V", "Lma/y0$a;", "propertySearchFiltersData", "J4", "(Lma/y0$a;)V", "H4", "C4", "n4", "d", "Ljava/util/List;", "e", "Lmd0/ge3;", PhoneLaunchActivity.TAG, "Ltz2/v;", "g", "Lxv3/k0;", "h", "Z", "i", "j", "k", "l", "m", "Ljava/lang/Integer;", "getQuickFilterIndex", "()Ljava/lang/Integer;", "n", "Ljava/lang/String;", "Z3", "o", "Ltz2/o;", "p", "Lmd0/w23;", "Y3", "()Lmd0/w23;", "q", "Lmd0/ty2;", "X3", "()Lmd0/ty2;", "r", "Lkotlin/Lazy;", "W3", "initialSelections", "s", "newSelections", "Ln0/i1;", "Lor2/c;", "t", "Ln0/i1;", "_sortAndFilterState", "Law3/d0;", "Lma/w0;", "u", "Law3/d0;", "_searchCriteriaInputFlow", Defaults.ABLY_VERSION_PARAM, "_footerUpdateSearchCriteriaFlow", "Law3/i0;", "w", "Law3/i0;", "a4", "()Law3/i0;", "searchCriteriaInputFlow", "x", "V3", "footerUpdateSearchCriteriaFlow", "Ln0/d3;", "y", "Ln0/d3;", "e4", "()Ln0/d3;", "sortAndFilterState", "Lxv3/b2;", "z", "Lxv3/b2;", "handleFilterInteractionJob", "A", "cachedFilterActions", "B", "_isLoading", "C", "d4", "sortAndFilterFooterState", "D", "hasAiFiltersBeenCleared", "Lkotlin/Function1;", "E", "Lkotlin/jvm/functions/Function1;", "U3", "()Lkotlin/jvm/functions/Function1;", "filterAction", "o4", "isLoading", "F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: or2.h */
/* loaded from: classes2.dex */
public final class C58282h extends AbstractC4086d1 {

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: G */
    public static final int f231855G = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public List<? extends InterfaceC5119b> cachedFilterActions;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> _isLoading;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<AbstractC58276b> sortAndFilterFooterState;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean hasAiFiltersBeenCleared;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final Function1<InterfaceC5119b, Unit> filterAction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<ShoppingSortAndFilterSection> sections;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ShoppingSearchCriteriaInput searchCriteria;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 defaultDispatcher;

    /* renamed from: h, reason: from kotlin metadata */
    public final boolean isDynamicFooterEnabled;

    /* renamed from: i, reason: from kotlin metadata */
    public final boolean isFacetCountEnabled;

    /* renamed from: j, reason: from kotlin metadata */
    public final boolean isModalResultCountEnabled;

    /* renamed from: k, reason: from kotlin metadata */
    public final boolean isModalRefreshEnabled;

    /* renamed from: l, reason: from kotlin metadata */
    public final boolean isFooterProviderAvailable;

    /* renamed from: m, reason: from kotlin metadata */
    public final Integer quickFilterIndex;

    /* renamed from: n, reason: from kotlin metadata */
    public final String quickFilterId;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: p, reason: from kotlin metadata */
    public final PropertySearchCriteriaInput propertySearchCriteriaInput;

    /* renamed from: q, reason: from kotlin metadata */
    public final ProductShoppingCriteriaInput productShoppingCriteriaInput;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy initialSelections;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public List<? extends AbstractC5120c> newSelections;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<SortAndFilterState> _sortAndFilterState;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<AbstractC46506w0<ShoppingSearchCriteriaInput>> _searchCriteriaInputFlow;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<ShoppingSearchCriteriaInput> _footerUpdateSearchCriteriaFlow;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<AbstractC46506w0<ShoppingSearchCriteriaInput>> searchCriteriaInputFlow;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<ShoppingSearchCriteriaInput> footerUpdateSearchCriteriaFlow;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<SortAndFilterState> sortAndFilterState;

    /* renamed from: z, reason: from kotlin metadata */
    public InterfaceC84046b2 handleFilterInteractionJob;

    /* compiled from: SortAndFilterViewModel.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00108\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, m122960d2 = {"Lor2/h$a;", "", "<init>", "()V", "Lzj/cb;", "sortAndFilter", "", "Lzj/pa;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzj/cb;)Ljava/util/List;", "Lzj/fd;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lzj/cb;)Lzj/fd;", "Lzj/cb$e;", "b", "(Lzj/cb;)Lzj/cb$e;", "", "QUICK_FILTER_SELECTION_ID", "Ljava/lang/String;", "HOTEL_NAME_FILTER_ID", "HOTEL_ID_FILTER_ID", "SEARCH_ID", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: or2.h$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final List<ShoppingSortAndFilterSection> m182396a(@NotNull ShoppingSortAndFilters sortAndFilter) {
            Intrinsics.checkNotNullParameter(sortAndFilter, "sortAndFilter");
            ArrayList arrayList = new ArrayList();
            List<ShoppingSortAndFilters.SortSection> listM275032i = sortAndFilter.m275032i();
            if (listM275032i != null) {
                Iterator<T> it = listM275032i.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ShoppingSortAndFilters.SortSection) it.next()).getShoppingSortAndFilterSection());
                }
            }
            List<ShoppingSortAndFilters.FilterSection> listM275028e = sortAndFilter.m275028e();
            if (listM275028e != null) {
                Iterator<T> it4 = listM275028e.iterator();
                while (it4.hasNext()) {
                    arrayList.add(((ShoppingSortAndFilters.FilterSection) it4.next()).getShoppingSortAndFilterSection());
                }
            }
            return arrayList;
        }

        /* renamed from: b */
        public final ShoppingSortAndFilters.OnShoppingSortAndFilterDialogContainer m182397b(ShoppingSortAndFilters sortAndFilter) {
            Object next;
            List<ShoppingSortAndFilters.Container> listM275027d = sortAndFilter.m275027d();
            if (listM275027d != null) {
                Iterator<T> it = listM275027d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    ShoppingSortAndFilters.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer = ((ShoppingSortAndFilters.Container) next).getOnShoppingSortAndFilterDialogContainer();
                    if ((onShoppingSortAndFilterDialogContainer != null ? onShoppingSortAndFilterDialogContainer.getView() : null) == dl3.f189875i) {
                        break;
                    }
                }
                ShoppingSortAndFilters.Container container = (ShoppingSortAndFilters.Container) next;
                if (container != null) {
                    return container.getOnShoppingSortAndFilterDialogContainer();
                }
            }
            return null;
        }

        /* renamed from: c */
        public final UiToolbar m182398c(@NotNull ShoppingSortAndFilters sortAndFilter) {
            ShoppingSortAndFilters.Toolbar1 toolbar;
            UiToolbar uiToolbar;
            Intrinsics.checkNotNullParameter(sortAndFilter, "sortAndFilter");
            ShoppingSortAndFilters.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainerM182397b = m182397b(sortAndFilter);
            if (onShoppingSortAndFilterDialogContainerM182397b != null && (toolbar = onShoppingSortAndFilterDialogContainerM182397b.getToolbar()) != null && (uiToolbar = toolbar.getUiToolbar()) != null) {
                return uiToolbar;
            }
            ShoppingSortAndFilters.Toolbar toolbar2 = sortAndFilter.getToolbar();
            if (toolbar2 != null) {
                return toolbar2.getUiToolbar();
            }
            return null;
        }

        public Companion() {
        }
    }

    /* compiled from: SortAndFilterViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.viewmodel.SortAndFilterViewModel$filterAction$1$1", m123675f = "SortAndFilterViewModel.kt", m123676l = {186}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: or2.h$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f231884d;

        /* renamed from: e */
        public Object f231885e;

        /* renamed from: f */
        public Object f231886f;

        /* renamed from: g */
        public Object f231887g;

        /* renamed from: h */
        public Object f231888h;

        /* renamed from: i */
        public Object f231889i;

        /* renamed from: j */
        public int f231890j;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C58282h.this.new b(continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Path cross not found for [B:23:0x00c5, B:26:0x00cd], limit reached: 44 */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00de  */
        /* JADX WARN: Type inference failed for: r5v18, types: [T, or2.c] */
        /* JADX WARN: Type inference failed for: r5v2, types: [T, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v33, types: [T, or2.c] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00ae -> B:21:0x00b0). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instructions count: 349
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: or2.C58282h.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SortAndFilterViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "", "Lzj/pa$a;", "<anonymous>", "(Lxv3/o0;)Ljava/util/List;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.viewmodel.SortAndFilterViewModel$updateFields$2", m123675f = "SortAndFilterViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: or2.h$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super List<ShoppingSortAndFilterSection.Field>>, Object> {

        /* renamed from: d */
        public int f231892d;

        /* renamed from: e */
        public final /* synthetic */ List<ShoppingSortAndFilterSection.Field> f231893e;

        /* renamed from: f */
        public final /* synthetic */ C58282h f231894f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC5119b f231895g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<ShoppingSortAndFilterSection.Field> list, C58282h c58282h, InterfaceC5119b interfaceC5119b, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f231893e = list;
            this.f231894f = c58282h;
            this.f231895g = interfaceC5119b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f231893e, this.f231894f, this.f231895g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f231892d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ArrayList arrayList = new ArrayList();
            List<ShoppingSortAndFilterSection.Field> list = this.f231893e;
            C58282h c58282h = this.f231894f;
            InterfaceC5119b interfaceC5119b = this.f231895g;
            for (ShoppingSortAndFilterSection.Field field : list) {
                ShoppingSortAndFilterField shoppingSortAndFilterFieldM182360M4 = c58282h.m182360M4(field.getShoppingSortAndFilterField(), interfaceC5119b);
                ShoppingMutexField shoppingMutexField = field.getShoppingMutexField();
                arrayList.add(ShoppingSortAndFilterSection.Field.m275885b(field, null, shoppingSortAndFilterFieldM182360M4, shoppingMutexField != null ? c58282h.m182355G4(shoppingMutexField, interfaceC5119b) : null, 1, null));
            }
            return arrayList;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super List<ShoppingSortAndFilterSection.Field>> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SortAndFilterViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "", "Lzj/pa;", "<anonymous>", "(Lxv3/o0;)Ljava/util/List;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.viewmodel.SortAndFilterViewModel$updateSections$2", m123675f = "SortAndFilterViewModel.kt", m123676l = {537}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: or2.h$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super List<ShoppingSortAndFilterSection>>, Object> {

        /* renamed from: d */
        public Object f231896d;

        /* renamed from: e */
        public Object f231897e;

        /* renamed from: f */
        public Object f231898f;

        /* renamed from: g */
        public Object f231899g;

        /* renamed from: h */
        public Object f231900h;

        /* renamed from: i */
        public Object f231901i;

        /* renamed from: j */
        public int f231902j;

        /* renamed from: k */
        public final /* synthetic */ List<ShoppingSortAndFilterSection> f231903k;

        /* renamed from: l */
        public final /* synthetic */ C58282h f231904l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC5119b f231905m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(List<ShoppingSortAndFilterSection> list, C58282h c58282h, InterfaceC5119b interfaceC5119b, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f231903k = list;
            this.f231904l = c58282h;
            this.f231905m = interfaceC5119b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f231903k, this.f231904l, this.f231905m, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x007c A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006f -> B:17:0x0070). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.f231902j
                r2 = 1
                if (r1 == 0) goto L2f
                if (r1 != r2) goto L27
                java.lang.Object r1 = r9.f231901i
                java.util.List r1 = (java.util.List) r1
                java.lang.Object r3 = r9.f231900h
                zj.pa r3 = (p813zj.ShoppingSortAndFilterSection) r3
                java.lang.Object r4 = r9.f231899g
                java.util.Iterator r4 = (java.util.Iterator) r4
                java.lang.Object r5 = r9.f231898f
                ar2.b r5 = (ar2.InterfaceC5119b) r5
                java.lang.Object r6 = r9.f231897e
                or2.h r6 = (or2.C58282h) r6
                java.lang.Object r7 = r9.f231896d
                java.util.List r7 = (java.util.List) r7
                kotlin.ResultKt.m122984b(r10)
                goto L70
            L27:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L2f:
                kotlin.ResultKt.m122984b(r10)
                java.util.ArrayList r10 = new java.util.ArrayList
                r10.<init>()
                java.util.List<zj.pa> r1 = r9.f231903k
                if (r1 == 0) goto L7d
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                or2.h r3 = r9.f231904l
                ar2.b r4 = r9.f231905m
                java.util.Iterator r1 = r1.iterator()
                r6 = r3
                r5 = r4
                r4 = r1
                r1 = r10
            L49:
                boolean r10 = r4.hasNext()
                if (r10 == 0) goto L7c
                java.lang.Object r10 = r4.next()
                r3 = r10
                zj.pa r3 = (p813zj.ShoppingSortAndFilterSection) r3
                java.util.List r10 = r3.m275883c()
                r9.f231896d = r1
                r9.f231897e = r6
                r9.f231898f = r5
                r9.f231899g = r4
                r9.f231900h = r3
                r9.f231901i = r1
                r9.f231902j = r2
                java.lang.Object r10 = or2.C58282h.m182331L3(r6, r10, r5, r9)
                if (r10 != r0) goto L6f
                return r0
            L6f:
                r7 = r1
            L70:
                java.util.List r10 = (java.util.List) r10
                r8 = 0
                zj.pa r10 = p813zj.ShoppingSortAndFilterSection.m275881b(r3, r8, r10, r2, r8)
                r1.add(r10)
                r1 = r7
                goto L49
            L7c:
                return r1
            L7d:
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: or2.C58282h.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super List<ShoppingSortAndFilterSection>> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SortAndFilterViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.viewmodel.SortAndFilterViewModel$updateShoppingSearchCriteriaInput$1", m123675f = "SortAndFilterViewModel.kt", m123676l = {282, 339, 344}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: or2.h$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f231906d;

        /* renamed from: f */
        public final /* synthetic */ boolean f231908f;

        /* renamed from: g */
        public final /* synthetic */ boolean f231909g;

        /* compiled from: SortAndFilterViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lmd0/ge3;", "<anonymous>", "(Lxv3/o0;)Lmd0/ge3;"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.viewmodel.SortAndFilterViewModel$updateShoppingSearchCriteriaInput$1$newCriteria$1", m123675f = "SortAndFilterViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: or2.h$e$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super ShoppingSearchCriteriaInput>, Object> {

            /* renamed from: d */
            public int f231910d;

            /* renamed from: e */
            public final /* synthetic */ C58282h f231911e;

            /* renamed from: f */
            public final /* synthetic */ boolean f231912f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C58282h c58282h, boolean z14, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f231911e = c58282h;
                this.f231912f = z14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f231911e, this.f231912f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Map mapM123590j;
                Map mapM123590j2;
                Map mapM123590j3;
                Map mapM123590j4;
                Map mapM123590j5;
                Map mapM123590j6;
                C23268a.m68194g();
                if (this.f231910d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                List<SelectedValueInput> listM146515a = this.f231911e.searchCriteria.m150482g().m146515a();
                if (listM146515a != null) {
                    mapM123590j = new LinkedHashMap();
                    for (SelectedValueInput selectedValueInput : listM146515a) {
                        String id4 = selectedValueInput.getId();
                        Object arrayList = mapM123590j.get(id4);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            mapM123590j.put(id4, arrayList);
                        }
                        ((List) arrayList).add(selectedValueInput.getValue());
                    }
                } else {
                    mapM123590j = C41077t.m123590j();
                }
                C58282h c58282h = this.f231911e;
                List<SelectedValueInput> listM182393x4 = c58282h.m182393x4(c58282h.m182367W3());
                if (listM182393x4 != null) {
                    mapM123590j2 = new LinkedHashMap();
                    for (SelectedValueInput selectedValueInput2 : listM182393x4) {
                        String id5 = selectedValueInput2.getId();
                        Object arrayList2 = mapM123590j2.get(id5);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            mapM123590j2.put(id5, arrayList2);
                        }
                        ((List) arrayList2).add(selectedValueInput2.getValue());
                    }
                } else {
                    mapM123590j2 = C41077t.m123590j();
                }
                C58282h c58282h2 = this.f231911e;
                List<SelectedValueInput> listM182393x42 = c58282h2.m182393x4(c58282h2.newSelections);
                if (listM182393x42 != null) {
                    mapM123590j3 = new LinkedHashMap();
                    for (SelectedValueInput selectedValueInput3 : listM182393x42) {
                        String id6 = selectedValueInput3.getId();
                        Object arrayList3 = mapM123590j3.get(id6);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            mapM123590j3.put(id6, arrayList3);
                        }
                        ((List) arrayList3).add(selectedValueInput3.getValue());
                    }
                } else {
                    mapM123590j3 = C41077t.m123590j();
                }
                List<RangeValueInput> listM146515a2 = this.f231911e.searchCriteria.m150481f().m146515a();
                if (listM146515a2 != null) {
                    mapM123590j4 = new LinkedHashMap();
                    for (RangeValueInput rangeValueInput : listM146515a2) {
                        String id7 = rangeValueInput.getId();
                        Object arrayList4 = mapM123590j4.get(id7);
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            mapM123590j4.put(id7, arrayList4);
                        }
                        ((List) arrayList4).add(new Pair(Boxing.m123672d(rangeValueInput.getMin()), Boxing.m123672d(rangeValueInput.getMax())));
                    }
                } else {
                    mapM123590j4 = C41077t.m123590j();
                }
                C58282h c58282h3 = this.f231911e;
                List<RangeValueInput> listM182392w4 = c58282h3.m182392w4(c58282h3.m182367W3());
                if (listM182392w4 != null) {
                    mapM123590j5 = new LinkedHashMap();
                    for (RangeValueInput rangeValueInput2 : listM182392w4) {
                        String id8 = rangeValueInput2.getId();
                        Object arrayList5 = mapM123590j5.get(id8);
                        if (arrayList5 == null) {
                            arrayList5 = new ArrayList();
                            mapM123590j5.put(id8, arrayList5);
                        }
                        ((List) arrayList5).add(new Pair(Boxing.m123672d(rangeValueInput2.getMin()), Boxing.m123672d(rangeValueInput2.getMax())));
                    }
                } else {
                    mapM123590j5 = C41077t.m123590j();
                }
                C58282h c58282h4 = this.f231911e;
                List<RangeValueInput> listM182392w42 = c58282h4.m182392w4(c58282h4.newSelections);
                if (listM182392w42 != null) {
                    mapM123590j6 = new LinkedHashMap();
                    for (RangeValueInput rangeValueInput3 : listM182392w42) {
                        String id9 = rangeValueInput3.getId();
                        Object arrayList6 = mapM123590j6.get(id9);
                        if (arrayList6 == null) {
                            arrayList6 = new ArrayList();
                            mapM123590j6.put(id9, arrayList6);
                        }
                        ((List) arrayList6).add(new Pair(Boxing.m123672d(rangeValueInput3.getMin()), Boxing.m123672d(rangeValueInput3.getMax())));
                    }
                } else {
                    mapM123590j6 = C41077t.m123590j();
                }
                List listM182395z4 = this.f231911e.m182395z4(mapM123590j, mapM123590j2, mapM123590j3);
                List arrayList7 = null;
                if (listM182395z4.isEmpty()) {
                    listM182395z4 = null;
                }
                List listM182394y4 = this.f231911e.m182394y4(mapM123590j4, mapM123590j5, mapM123590j6);
                if (listM182394y4.isEmpty()) {
                    listM182394y4 = null;
                }
                if (this.f231911e.hasAiFiltersBeenCleared || this.f231912f) {
                    this.f231911e.hasAiFiltersBeenCleared = true;
                    if (listM182395z4 != null) {
                        arrayList7 = new ArrayList();
                        for (Object obj2 : listM182395z4) {
                            SelectedValueInput selectedValueInput4 = (SelectedValueInput) obj2;
                            if (!Intrinsics.m123810e(selectedValueInput4.getId(), "ai_search_input") && !C32769a.f123370a.m97260a().contains(selectedValueInput4.getId())) {
                                arrayList7.add(obj2);
                            }
                        }
                    }
                } else {
                    arrayList7 = listM182395z4;
                }
                ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.f231911e.searchCriteria;
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                return ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInput, null, null, null, companion.m146519c(listM182394y4), companion.m146519c(arrayList7), 7, null);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super ShoppingSearchCriteriaInput> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z14, boolean z15, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f231908f = z14;
            this.f231909g = z15;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C58282h.this.new e(this.f231908f, this.f231909g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x00b3, code lost:
        
            if (r1.emit(r13, r12) == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00c7, code lost:
        
            if (r13.emit(r1, r12) == r0) goto L31;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r12.f231906d
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L23
                if (r1 == r4) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                goto L1a
            L12:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1a:
                kotlin.ResultKt.m122984b(r13)
                goto Lca
            L1f:
                kotlin.ResultKt.m122984b(r13)
                goto L40
            L23:
                kotlin.ResultKt.m122984b(r13)
                or2.h r13 = or2.C58282h.this
                xv3.k0 r13 = or2.C58282h.m182342s3(r13)
                or2.h$e$a r1 = new or2.h$e$a
                or2.h r5 = or2.C58282h.this
                boolean r6 = r12.f231909g
                r7 = 0
                r1.<init>(r5, r6, r7)
                r12.f231906d = r4
                java.lang.Object r13 = xv3.C84078i.m264606g(r13, r1, r12)
                if (r13 != r0) goto L40
                goto Lc9
            L40:
                r4 = r13
                md0.ge3 r4 = (md0.ShoppingSearchCriteriaInput) r4
                boolean r13 = r12.f231908f
                if (r13 == 0) goto Lb6
                ma.w0 r13 = r4.m150482g()
                java.lang.Object r13 = r13.m146515a()
                java.util.List r13 = (java.util.List) r13
                if (r13 != 0) goto L57
                java.util.List r13 = kotlin.collections.C41063f.m123527n()
            L57:
                java.lang.Iterable r13 = (java.lang.Iterable) r13
                java.util.Set r13 = kotlin.collections.CollectionsKt.m123360u1(r13)
                or2.h r1 = or2.C58282h.this
                n0.i1 r1 = or2.C58282h.m182320B3(r1)
                java.lang.Object r1 = r1.getValue()
                or2.c r1 = (or2.SortAndFilterState) r1
                or2.b r1 = r1.getFooter()
                java.util.List r1 = r1.m182307c()
                if (r1 == 0) goto L90
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.Iterator r1 = r1.iterator()
            L79:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L90
                java.lang.Object r2 = r1.next()
                java.lang.String r2 = (java.lang.String) r2
                md0.t93 r5 = new md0.t93
                java.lang.String r6 = "results_count_quick_filter_id"
                r5.<init>(r6, r2)
                r13.add(r5)
                goto L79
            L90:
                or2.h r1 = or2.C58282h.this
                aw3.d0 r1 = or2.C58282h.m182348y3(r1)
                ma.w0$b r2 = ma.AbstractC46506w0.INSTANCE
                java.lang.Iterable r13 = (java.lang.Iterable) r13
                java.util.List r13 = kotlin.collections.CollectionsKt.m123352q1(r13)
                ma.w0 r9 = r2.m146519c(r13)
                r10 = 15
                r11 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                md0.ge3 r13 = md0.ShoppingSearchCriteriaInput.m150476b(r4, r5, r6, r7, r8, r9, r10, r11)
                r12.f231906d = r3
                java.lang.Object r12 = r1.emit(r13, r12)
                if (r12 != r0) goto Lca
                goto Lc9
            Lb6:
                or2.h r13 = or2.C58282h.this
                aw3.d0 r13 = or2.C58282h.m182319A3(r13)
                ma.w0$c r1 = new ma.w0$c
                r1.<init>(r4)
                r12.f231906d = r2
                java.lang.Object r12 = r13.emit(r1, r12)
                if (r12 != r0) goto Lca
            Lc9:
                return r0
            Lca:
                kotlin.Unit r12 = kotlin.Unit.f159932a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: or2.C58282h.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ C58282h(java.util.List r20, p813zj.UiToolbar r21, p813zj.ShoppingSortAndFilterFooter r22, md0.ShoppingSearchCriteriaInput r23, tz2.InterfaceC74590v r24, xv3.AbstractC84087k0 r25, boolean r26, boolean r27, boolean r28, boolean r29, boolean r30, java.lang.Integer r31, java.lang.String r32, tz2.AbstractC74583o r33, md0.PropertySearchCriteriaInput r34, md0.ProductShoppingCriteriaInput r35, int r36, kotlin.jvm.internal.DefaultConstructorMarker r37) {
        /*
            r19 = this;
            r0 = r36
            r1 = r0 & 4
            if (r1 == 0) goto Lc
            zj.fa r1 = br2.C6916a.m29701a()
            r5 = r1
            goto Le
        Lc:
            r5 = r22
        Le:
            r1 = r0 & 32
            if (r1 == 0) goto L18
            xv3.k0 r1 = xv3.C84060e1.m264494a()
            r8 = r1
            goto L1a
        L18:
            r8 = r25
        L1a:
            r1 = r0 & 64
            r2 = 0
            if (r1 == 0) goto L21
            r9 = r2
            goto L23
        L21:
            r9 = r26
        L23:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L29
            r10 = r2
            goto L2b
        L29:
            r10 = r27
        L2b:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L31
            r11 = r2
            goto L33
        L31:
            r11 = r28
        L33:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L39
            r12 = r2
            goto L3b
        L39:
            r12 = r29
        L3b:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L41
            r13 = r2
            goto L43
        L41:
            r13 = r30
        L43:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            r2 = 0
            if (r1 == 0) goto L4a
            r14 = r2
            goto L4c
        L4a:
            r14 = r31
        L4c:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L52
            r15 = r2
            goto L54
        L52:
            r15 = r32
        L54:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L5b
            r17 = r2
            goto L5d
        L5b:
            r17 = r34
        L5d:
            r1 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r1
            if (r0 == 0) goto L72
            r18 = r2
            r3 = r20
            r4 = r21
            r6 = r23
            r7 = r24
            r16 = r33
            r2 = r19
            goto L80
        L72:
            r18 = r35
            r2 = r19
            r3 = r20
            r4 = r21
            r6 = r23
            r7 = r24
            r16 = r33
        L80:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: or2.C58282h.<init>(java.util.List, zj.fd, zj.fa, md0.ge3, tz2.v, xv3.k0, boolean, boolean, boolean, boolean, boolean, java.lang.Integer, java.lang.String, tz2.o, md0.w23, md0.ty2, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* renamed from: D4 */
    public static final AbstractC58276b m182323D4(C58282h c58282h) {
        return c58282h._sortAndFilterState.getValue().getFooter();
    }

    /* renamed from: L4 */
    public static /* synthetic */ void m182332L4(C58282h c58282h, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        if ((i14 & 2) != 0) {
            z15 = false;
        }
        c58282h.m182359K4(z14, z15);
    }

    /* renamed from: S3 */
    public static final Unit m182336S3(C58282h c58282h, InterfaceC5119b filterAction) {
        Intrinsics.checkNotNullParameter(filterAction, "filterAction");
        InterfaceC84046b2 interfaceC84046b2 = c58282h.handleFilterInteractionJob;
        if (interfaceC84046b2 == null || interfaceC84046b2.mo264437r()) {
            c58282h.cachedFilterActions = C41062e.m123518e(filterAction);
        } else {
            c58282h.cachedFilterActions = CollectionsKt.m123320W0(c58282h.cachedFilterActions, filterAction);
            InterfaceC84046b2 interfaceC84046b22 = c58282h.handleFilterInteractionJob;
            if (interfaceC84046b22 != null) {
                InterfaceC84046b2.a.m264439a(interfaceC84046b22, null, 1, null);
            }
        }
        c58282h.handleFilterInteractionJob = C84086k.m264625d(C4089e1.m18680a(c58282h), null, null, c58282h.new b(null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: h4 */
    public static final List m182337h4(C58282h c58282h) {
        return c58282h.m182372b4();
    }

    /* renamed from: A4 */
    public final boolean m182350A4() {
        return this.isFacetCountEnabled || this.isModalRefreshEnabled;
    }

    /* renamed from: B4 */
    public final boolean m182351B4() {
        return this.isDynamicFooterEnabled || this.isModalResultCountEnabled || this.isFacetCountEnabled || this.isModalRefreshEnabled;
    }

    /* renamed from: C4 */
    public final boolean m182352C4() {
        return this.quickFilterIndex == null && !this.hasAiFiltersBeenCleared && C20553o.m60014a(this.searchCriteria);
    }

    /* renamed from: E4 */
    public final void m182353E4(ShoppingSortAndFilterFooter sortAndFilterFooter) {
        AbstractC58276b abstractC58276bM182308d;
        InterfaceC53449i1<SortAndFilterState> interfaceC53449i1 = this._sortAndFilterState;
        SortAndFilterState value = this.sortAndFilterState.getValue();
        if (sortAndFilterFooter == null || (abstractC58276bM182308d = this.sortAndFilterState.getValue().getFooter().m182310f(new AbstractC58275a.DefaultFilterFooter(sortAndFilterFooter))) == null) {
            abstractC58276bM182308d = this.sortAndFilterState.getValue().getFooter().m182308d();
        }
        interfaceC53449i1.setValue(SortAndFilterState.m182312b(value, null, null, abstractC58276bM182308d, 3, null));
    }

    /* renamed from: F4 */
    public final Object m182354F4(List<ShoppingSortAndFilterSection.Field> list, InterfaceC5119b interfaceC5119b, Continuation<? super List<ShoppingSortAndFilterSection.Field>> continuation) {
        return C84078i.m264606g(this.defaultDispatcher, new c(list, this, interfaceC5119b, null), continuation);
    }

    /* renamed from: G4 */
    public final ShoppingMutexField m182355G4(ShoppingMutexField shoppingMutexField, InterfaceC5119b action) {
        List<ShoppingMutexField.Option> listM122970e;
        Pair<List<ShoppingMutexField.Option>, List<AbstractC5120c>> pairM59975B = C20550l.m59975B(shoppingMutexField, action, this.newSelections);
        List<AbstractC5120c> listM122971f = pairM59975B != null ? pairM59975B.m122971f() : null;
        if (listM122971f == null) {
            listM122971f = C41063f.m123527n();
        }
        this.newSelections = listM122971f;
        ArrayList arrayList = new ArrayList();
        if (pairM59975B != null && (listM122970e = pairM59975B.m122970e()) != null) {
            for (ShoppingMutexField.Option option : listM122970e) {
                ShoppingMutexFieldOption.MutexOption mutexOption = option.getShoppingMutexFieldOption().getMutexOption();
                arrayList.add(ShoppingMutexField.Option.m275804b(option, null, ShoppingMutexFieldOption.m275985b(option.getShoppingMutexFieldOption(), ShoppingMutexFieldOption.MutexOption.m275989b(mutexOption, null, m182360M4(mutexOption.getShoppingSortAndFilterField(), action), 1, null), null, 2, null), 1, null));
            }
        }
        return ShoppingMutexField.m275798b(shoppingMutexField, null, null, arrayList, null, 11, null);
    }

    /* renamed from: H4 */
    public final void m182356H4(InterfaceC46510y0.a propertySearchFiltersData) {
        PropertySearchResultCountQuery.OnShoppingSortAndFilters onShoppingSortAndFilters;
        List<ShoppingSortAndFilterSection> listM182361P3;
        this._isLoading.setValue(Boolean.FALSE);
        if (propertySearchFiltersData instanceof PropertySearchUniversalFiltersQuery.Data) {
            ShoppingSortAndFilters shoppingSortAndFilters = ((PropertySearchUniversalFiltersQuery.Data) propertySearchFiltersData).getPropertySearch().getUniversalSortAndFilter().getShoppingSortAndFilters();
            listM182361P3 = Intrinsics.m123810e(this.quickFilterId, "AllFilters") ? m182362Q3(shoppingSortAndFilters) : m182363R3(shoppingSortAndFilters.getQuickAccessFiltersOnShoppingSortAndFilters());
        } else if (!(propertySearchFiltersData instanceof PropertySearchResultCountQuery.Data) || (onShoppingSortAndFilters = ((PropertySearchResultCountQuery.Data) propertySearchFiltersData).getPropertySearch().getUniversalSortAndFilter().getOnShoppingSortAndFilters()) == null) {
            return;
        } else {
            listM182361P3 = Intrinsics.m123810e(this.quickFilterId, "AllFilters") ? m182361P3(onShoppingSortAndFilters) : m182363R3(onShoppingSortAndFilters.getQuickAccessFiltersOnShoppingSortAndFilters());
        }
        InterfaceC53449i1<SortAndFilterState> interfaceC53449i1 = this._sortAndFilterState;
        SortAndFilterState value = this.sortAndFilterState.getValue();
        if (listM182361P3 == null) {
            listM182361P3 = this.sortAndFilterState.getValue().m182315d();
        }
        interfaceC53449i1.setValue(SortAndFilterState.m182312b(value, listM182361P3, null, null, 6, null));
    }

    /* renamed from: I4 */
    public final Object m182357I4(List<ShoppingSortAndFilterSection> list, InterfaceC5119b interfaceC5119b, Continuation<? super List<ShoppingSortAndFilterSection>> continuation) {
        return C84078i.m264606g(this.defaultDispatcher, new d(list, this, interfaceC5119b, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /* renamed from: J4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m182358J4(ma.InterfaceC46510y0.a r9) {
        /*
            r8 = this;
            n0.i1<java.lang.Boolean> r0 = r8._isLoading
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setValue(r1)
            n0.i1<or2.c> r0 = r8._sortAndFilterState
            n0.d3<or2.c> r1 = r8.sortAndFilterState
            java.lang.Object r1 = r1.getValue()
            r2 = r1
            or2.c r2 = (or2.SortAndFilterState) r2
            if (r9 == 0) goto L63
            boolean r1 = r9 instanceof p325iv.PropertySearchUniversalFiltersQuery.Data
            if (r1 == 0) goto L2b
            iv.c$c r9 = (p325iv.PropertySearchUniversalFiltersQuery.Data) r9
            iv.c$e r9 = r9.getPropertySearch()
            iv.c$g r9 = r9.getUniversalSortAndFilter()
            zj.cb r9 = r9.getShoppingSortAndFilters()
            java.util.List r9 = r8.m182362Q3(r9)
            goto L5e
        L2b:
            boolean r1 = r9 instanceof p254fz.PropertySearchResultCountQuery.Data
            if (r1 == 0) goto L52
            fz.b$b r9 = (p254fz.PropertySearchResultCountQuery.Data) r9
            fz.b$g r9 = r9.getPropertySearch()
            fz.b$j r9 = r9.getUniversalSortAndFilter()
            fz.b$f r9 = r9.getOnShoppingSortAndFilters()
            if (r9 == 0) goto L45
            java.util.List r9 = r8.m182361P3(r9)
            if (r9 != 0) goto L5e
        L45:
            n0.d3<or2.c> r9 = r8.sortAndFilterState
            java.lang.Object r9 = r9.getValue()
            or2.c r9 = (or2.SortAndFilterState) r9
            java.util.List r9 = r9.m182315d()
            goto L5e
        L52:
            n0.d3<or2.c> r9 = r8.sortAndFilterState
            java.lang.Object r9 = r9.getValue()
            or2.c r9 = (or2.SortAndFilterState) r9
            java.util.List r9 = r9.m182315d()
        L5e:
            if (r9 != 0) goto L61
            goto L63
        L61:
            r3 = r9
            goto L70
        L63:
            n0.d3<or2.c> r8 = r8.sortAndFilterState
            java.lang.Object r8 = r8.getValue()
            or2.c r8 = (or2.SortAndFilterState) r8
            java.util.List r9 = r8.m182315d()
            goto L61
        L70:
            r6 = 6
            r7 = 0
            r4 = 0
            r5 = 0
            or2.c r8 = or2.SortAndFilterState.m182312b(r2, r3, r4, r5, r6, r7)
            r0.setValue(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: or2.C58282h.m182358J4(ma.y0$a):void");
    }

    /* renamed from: K4 */
    public final void m182359K4(boolean isFooterUpdate, boolean clearAiSearchInput) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new e(isFooterUpdate, clearAiSearchInput, null), 3, null);
    }

    /* renamed from: M4 */
    public final ShoppingSortAndFilterField m182360M4(ShoppingSortAndFilterField field, InterfaceC5119b action) {
        ShoppingSelectionField shoppingSelectionFieldM275237b;
        ShoppingMultiSelectionField shoppingMultiSelectionFieldM275002b;
        ShoppingMultiSelectionTileField shoppingMultiSelectionTileFieldM275559b;
        ShoppingMultiSelectionStackedTileField shoppingMultiSelectionStackedTileFieldM275347b;
        ShoppingDropdownField shoppingDropdownFieldM276411b;
        ShoppingRangeField shoppingRangeFieldM274919b;
        ShoppingTextInputField shoppingTextInputFieldM122970e;
        ShoppingStepInputField shoppingStepInputFieldM122970e;
        ShoppingRangeTextInputField shoppingRangeTextInputFieldM276181b;
        ShoppingRangeTextInputField.ShoppingTextInputRange shoppingTextInputRange;
        ShoppingRangeField.Range rangeM274924b;
        ShoppingSelectionField shoppingSelectionField = field.getShoppingSelectionField();
        ShoppingSelectedFiltersField shoppingSelectedFiltersFieldM122970e = null;
        if (shoppingSelectionField != null) {
            List<ShoppingSelectionField.Option> listM275240d = shoppingSelectionField.m275240d();
            Pair<List<ShoppingSelectionField.Option>, List<AbstractC5120c>> pairM60031e = listM275240d != null ? C20555q.m60031e(listM275240d, action, this.newSelections) : null;
            List<AbstractC5120c> listM122971f = pairM60031e != null ? pairM60031e.m122971f() : null;
            if (listM122971f == null) {
                listM122971f = C41063f.m123527n();
            }
            this.newSelections = listM122971f;
            shoppingSelectionFieldM275237b = ShoppingSelectionField.m275237b(shoppingSelectionField, null, null, pairM60031e != null ? pairM60031e.m122970e() : null, null, 11, null);
        } else {
            shoppingSelectionFieldM275237b = null;
        }
        ShoppingMultiSelectionField shoppingMultiSelectionField = field.getShoppingMultiSelectionField();
        if (shoppingMultiSelectionField != null) {
            List<ShoppingMultiSelectionField.MultiSelectionOption> listM275005d = shoppingMultiSelectionField.m275005d();
            Pair<List<ShoppingMultiSelectionField.MultiSelectionOption>, List<AbstractC5120c>> pairM59960e = listM275005d != null ? C20541c.m59960e(listM275005d, action, this.newSelections) : null;
            List<AbstractC5120c> listM122971f2 = pairM59960e != null ? pairM59960e.m122971f() : null;
            if (listM122971f2 == null) {
                listM122971f2 = C41063f.m123527n();
            }
            this.newSelections = listM122971f2;
            shoppingMultiSelectionFieldM275002b = ShoppingMultiSelectionField.m275002b(shoppingMultiSelectionField, null, null, pairM59960e != null ? pairM59960e.m122970e() : null, null, 11, null);
        } else {
            shoppingMultiSelectionFieldM275002b = null;
        }
        ShoppingMultiSelectionTileField shoppingMultiSelectionTileField = field.getShoppingMultiSelectionTileField();
        if (shoppingMultiSelectionTileField != null) {
            Pair<List<ShoppingMultiSelectionTileField.TileMultiSelectionOption>, List<AbstractC5120c>> pairM59972e = C20543e.m59972e(shoppingMultiSelectionTileField.m275563e(), action, this.newSelections);
            List<AbstractC5120c> listM122971f3 = pairM59972e.m122971f();
            if (listM122971f3 == null) {
                listM122971f3 = C41063f.m123527n();
            }
            this.newSelections = listM122971f3;
            shoppingMultiSelectionTileFieldM275559b = ShoppingMultiSelectionTileField.m275559b(shoppingMultiSelectionTileField, null, null, pairM59972e.m122970e(), null, 11, null);
        } else {
            shoppingMultiSelectionTileFieldM275559b = null;
        }
        ShoppingMultiSelectionStackedTileField shoppingMultiSelectionStackedTileField = field.getShoppingMultiSelectionStackedTileField();
        if (shoppingMultiSelectionStackedTileField != null) {
            Pair<List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption>, List<AbstractC5120c>> pairM59966e = C20542d.m59966e(shoppingMultiSelectionStackedTileField.m275351e(), action, this.newSelections);
            List<AbstractC5120c> listM122971f4 = pairM59966e.m122971f();
            if (listM122971f4 == null) {
                listM122971f4 = C41063f.m123527n();
            }
            this.newSelections = listM122971f4;
            shoppingMultiSelectionStackedTileFieldM275347b = ShoppingMultiSelectionStackedTileField.m275347b(shoppingMultiSelectionStackedTileField, null, null, pairM59966e.m122970e(), null, 11, null);
        } else {
            shoppingMultiSelectionStackedTileFieldM275347b = null;
        }
        ShoppingDropdownField shoppingDropdownField = field.getShoppingDropdownField();
        if (shoppingDropdownField != null) {
            Pair<List<ShoppingDropdownField.DropdownFilterOption>, List<AbstractC5120c>> pairM59954d = C20540b.m59954d(shoppingDropdownField.m276413c(), action, this.newSelections);
            List<AbstractC5120c> listM122971f5 = pairM59954d.m122971f();
            if (listM122971f5 == null) {
                listM122971f5 = C41063f.m123527n();
            }
            this.newSelections = listM122971f5;
            shoppingDropdownFieldM276411b = ShoppingDropdownField.m276411b(shoppingDropdownField, null, pairM59954d.m122970e(), null, 5, null);
        } else {
            shoppingDropdownFieldM276411b = null;
        }
        ShoppingRangeField shoppingRangeField = field.getShoppingRangeField();
        if (shoppingRangeField != null) {
            ShoppingRangeField.Range range = shoppingRangeField.getRange();
            Pair<ShoppingRangeFilterOption, List<AbstractC5120c>> pairM60007d = C20551m.m60007d(range != null ? range.getShoppingRangeFilterOption() : null, action, this.newSelections);
            List<AbstractC5120c> listM122971f6 = pairM60007d.m122971f();
            if (listM122971f6 == null) {
                listM122971f6 = C41063f.m123527n();
            }
            this.newSelections = listM122971f6;
            ShoppingRangeField.Range range2 = shoppingRangeField.getRange();
            if (range2 != null) {
                ShoppingRangeFilterOption shoppingRangeFilterOptionM122970e = pairM60007d.m122970e();
                rangeM274924b = shoppingRangeFilterOptionM122970e != null ? ShoppingRangeField.Range.m274924b(range2, null, shoppingRangeFilterOptionM122970e, 1, null) : null;
            } else {
                rangeM274924b = null;
            }
            shoppingRangeFieldM274919b = ShoppingRangeField.m274919b(shoppingRangeField, null, rangeM274924b, null, 5, null);
        } else {
            shoppingRangeFieldM274919b = null;
        }
        ShoppingTextInputField shoppingTextInputField = field.getShoppingTextInputField();
        if (shoppingTextInputField != null) {
            Pair<ShoppingTextInputField, List<AbstractC5120c>> pairM60042f = C20557s.m60042f(shoppingTextInputField, action, this.newSelections);
            List<AbstractC5120c> listM122971f7 = pairM60042f.m122971f();
            if (listM122971f7 == null) {
                listM122971f7 = C41063f.m123527n();
            }
            this.newSelections = listM122971f7;
            shoppingTextInputFieldM122970e = pairM60042f.m122970e();
        } else {
            shoppingTextInputFieldM122970e = null;
        }
        ShoppingStepInputField shoppingStepInputField = field.getShoppingStepInputField();
        if (shoppingStepInputField != null) {
            Pair<ShoppingStepInputField, List<AbstractC5120c>> pairM60035c = C20556r.m60035c(shoppingStepInputField, action, this.newSelections);
            List<AbstractC5120c> listM122971f8 = pairM60035c.m122971f();
            if (listM122971f8 == null) {
                listM122971f8 = C41063f.m123527n();
            }
            this.newSelections = listM122971f8;
            shoppingStepInputFieldM122970e = pairM60035c.m122970e();
        } else {
            shoppingStepInputFieldM122970e = null;
        }
        ShoppingRangeTextInputField shoppingRangeTextInputField = field.getShoppingRangeTextInputField();
        if (shoppingRangeTextInputField != null) {
            Pair<ShoppingRangeTextFilterOption, List<AbstractC5120c>> pairM60012d = C20552n.m60012d(shoppingRangeTextInputField.getShoppingTextInputRange().getShoppingRangeTextFilterOption(), action, this.newSelections);
            List<AbstractC5120c> listM122971f9 = pairM60012d.m122971f();
            if (listM122971f9 == null) {
                listM122971f9 = C41063f.m123527n();
            }
            this.newSelections = listM122971f9;
            ShoppingRangeTextInputField.ShoppingTextInputRange shoppingTextInputRange2 = shoppingRangeTextInputField.getShoppingTextInputRange();
            ShoppingRangeTextFilterOption shoppingRangeTextFilterOptionM122970e = pairM60012d.m122970e();
            if (shoppingRangeTextFilterOptionM122970e == null || (shoppingTextInputRange = ShoppingRangeTextInputField.ShoppingTextInputRange.m276211b(shoppingTextInputRange2, null, shoppingRangeTextFilterOptionM122970e, 1, null)) == null) {
                shoppingTextInputRange = shoppingRangeTextInputField.getShoppingTextInputRange();
            }
            shoppingRangeTextInputFieldM276181b = ShoppingRangeTextInputField.m276181b(shoppingRangeTextInputField, null, null, null, null, null, null, shoppingTextInputRange, null, null, null, null, null, 4031, null);
        } else {
            shoppingRangeTextInputFieldM276181b = null;
        }
        ShoppingSelectedFiltersField shoppingSelectedFiltersField = field.getShoppingSelectedFiltersField();
        if (shoppingSelectedFiltersField != null) {
            Pair<ShoppingSelectedFiltersField, List<AbstractC5120c>> pairM60025k = C20554p.m60025k(shoppingSelectedFiltersField, action, this.newSelections);
            List<AbstractC5120c> listM122971f10 = pairM60025k.m122971f();
            if (listM122971f10 == null) {
                listM122971f10 = C41063f.m123527n();
            }
            this.newSelections = listM122971f10;
            shoppingSelectedFiltersFieldM122970e = pairM60025k.m122970e();
        }
        return ShoppingSortAndFilterField.m275088b(field, null, shoppingDropdownFieldM276411b, shoppingSelectionFieldM275237b, shoppingMultiSelectionFieldM275002b, shoppingRangeFieldM274919b, shoppingMultiSelectionTileFieldM275559b, shoppingMultiSelectionStackedTileFieldM275347b, shoppingTextInputFieldM122970e, shoppingStepInputFieldM122970e, shoppingSelectedFiltersFieldM122970e, shoppingRangeTextInputFieldM276181b, 1, null);
    }

    /* renamed from: P3 */
    public final List<ShoppingSortAndFilterSection> m182361P3(PropertySearchResultCountQuery.OnShoppingSortAndFilters shoppingSortAndFilters) {
        ArrayList arrayList = new ArrayList();
        List<PropertySearchResultCountQuery.SortSection> listM85012c = shoppingSortAndFilters.m85012c();
        if (listM85012c != null) {
            Iterator<T> it = listM85012c.iterator();
            while (it.hasNext()) {
                arrayList.add(((PropertySearchResultCountQuery.SortSection) it.next()).getShoppingSortAndFilterSection());
            }
        }
        List<PropertySearchResultCountQuery.FilterSection> listM85010a = shoppingSortAndFilters.m85010a();
        if (listM85010a != null) {
            Iterator<T> it4 = listM85010a.iterator();
            while (it4.hasNext()) {
                arrayList.add(((PropertySearchResultCountQuery.FilterSection) it4.next()).getShoppingSortAndFilterSection());
            }
        }
        return arrayList;
    }

    /* renamed from: Q3 */
    public final List<ShoppingSortAndFilterSection> m182362Q3(ShoppingSortAndFilters shoppingSortAndFilters) {
        ArrayList arrayList = new ArrayList();
        List<ShoppingSortAndFilters.SortSection> listM275032i = shoppingSortAndFilters.m275032i();
        if (listM275032i != null) {
            Iterator<T> it = listM275032i.iterator();
            while (it.hasNext()) {
                arrayList.add(((ShoppingSortAndFilters.SortSection) it.next()).getShoppingSortAndFilterSection());
            }
        }
        List<ShoppingSortAndFilters.FilterSection> listM275028e = shoppingSortAndFilters.m275028e();
        if (listM275028e != null) {
            Iterator<T> it4 = listM275028e.iterator();
            while (it4.hasNext()) {
                arrayList.add(((ShoppingSortAndFilters.FilterSection) it4.next()).getShoppingSortAndFilterSection());
            }
        }
        return arrayList;
    }

    /* renamed from: R3 */
    public final List<ShoppingSortAndFilterSection> m182363R3(QuickAccessFiltersOnShoppingSortAndFilters quickAccessFiltersOnShoppingSortAndFilters) {
        Object next;
        ShoppingSortAndFilterQuickFilter shoppingSortAndFilterQuickFilter;
        List<ShoppingSortAndFilterQuickFilter.Field> listM275615a;
        ShoppingQuickAccessFilterFields shoppingQuickAccessFilterFields;
        ShoppingQuickAccessFilterFields.FilterPill filterPill;
        EgdsPill egdsPill;
        EgdsBasicTriggerPill egdsBasicTriggerPill;
        EgdsPillCommonFields egdsPillCommonFields;
        List<QuickAccessFiltersOnShoppingSortAndFilters.QuickAccessFilter> listM276159b = quickAccessFiltersOnShoppingSortAndFilters.m276159b();
        if (listM276159b != null) {
            Iterator<T> it = listM276159b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ShoppingSortAndFilterQuickFilter shoppingSortAndFilterQuickFilter2 = ((QuickAccessFiltersOnShoppingSortAndFilters.QuickAccessFilter) next).getShoppingSortAndFilterQuickFilter();
                if (Intrinsics.m123810e((shoppingSortAndFilterQuickFilter2 == null || (shoppingQuickAccessFilterFields = shoppingSortAndFilterQuickFilter2.getShoppingQuickAccessFilterFields()) == null || (filterPill = shoppingQuickAccessFilterFields.getFilterPill()) == null || (egdsPill = filterPill.getEgdsPill()) == null || (egdsBasicTriggerPill = egdsPill.getEgdsBasicTriggerPill()) == null || (egdsPillCommonFields = egdsBasicTriggerPill.getEgdsPillCommonFields()) == null) ? null : egdsPillCommonFields.getId(), this.quickFilterId)) {
                    break;
                }
            }
            QuickAccessFiltersOnShoppingSortAndFilters.QuickAccessFilter quickAccessFilter = (QuickAccessFiltersOnShoppingSortAndFilters.QuickAccessFilter) next;
            if (quickAccessFilter != null && (shoppingSortAndFilterQuickFilter = quickAccessFilter.getShoppingSortAndFilterQuickFilter()) != null && (listM275615a = shoppingSortAndFilterQuickFilter.m275615a()) != null) {
                return C32861s1.m97542a0(listM275615a);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: T3 */
    public final DestinationInput m182364T3() {
        PrimaryPropertyCriteriaInput primary;
        DestinationInput destination;
        PropertySearchCriteriaInput propertySearchCriteriaInput = this.propertySearchCriteriaInput;
        return (propertySearchCriteriaInput == null || (primary = propertySearchCriteriaInput.getPrimary()) == null || (destination = primary.getDestination()) == null) ? new DestinationInput(null, null, null, null, null, null, null, 127, null) : destination;
    }

    @NotNull
    /* renamed from: U3 */
    public final Function1<InterfaceC5119b, Unit> m182365U3() {
        return this.filterAction;
    }

    @NotNull
    /* renamed from: V3 */
    public final InterfaceC5605i0<ShoppingSearchCriteriaInput> m182366V3() {
        return this.footerUpdateSearchCriteriaFlow;
    }

    /* renamed from: W3 */
    public final List<AbstractC5120c> m182367W3() {
        return (List) this.initialSelections.getValue();
    }

    /* renamed from: X3, reason: from getter */
    public final ProductShoppingCriteriaInput getProductShoppingCriteriaInput() {
        return this.productShoppingCriteriaInput;
    }

    /* renamed from: Y3, reason: from getter */
    public final PropertySearchCriteriaInput getPropertySearchCriteriaInput() {
        return this.propertySearchCriteriaInput;
    }

    /* renamed from: Z3, reason: from getter */
    public final String getQuickFilterId() {
        return this.quickFilterId;
    }

    @NotNull
    /* renamed from: a4 */
    public final InterfaceC5605i0<AbstractC46506w0<ShoppingSearchCriteriaInput>> m182371a4() {
        return this.searchCriteriaInputFlow;
    }

    /* renamed from: b4 */
    public final List<AbstractC5120c> m182372b4() {
        List<ShoppingMutexField.Option> listM275801d;
        List<ShoppingMutexField.Option> listM275801d2;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.sections.iterator();
        while (it.hasNext()) {
            for (ShoppingSortAndFilterSection.Field field : ((ShoppingSortAndFilterSection) it.next()).m275883c()) {
                m182373c4(field.getShoppingSortAndFilterField(), arrayList);
                ShoppingMutexField shoppingMutexField = field.getShoppingMutexField();
                if (shoppingMutexField != null && (listM275801d2 = shoppingMutexField.m275801d()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listM275801d2) {
                        if (m182387r4(((ShoppingMutexField.Option) obj).getShoppingMutexFieldOption().getMutexValue().getShoppingSelectableFilterOption())) {
                            arrayList2.add(obj);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(C41064g.m123540y(arrayList2, 10));
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        arrayList3.add(new OptionSelection(((ShoppingMutexField.Option) it4.next()).getShoppingMutexFieldOption().getMutexValue().getShoppingSelectableFilterOption()));
                    }
                    arrayList.addAll(arrayList3);
                }
                ShoppingMutexField shoppingMutexField2 = field.getShoppingMutexField();
                if (shoppingMutexField2 != null && (listM275801d = shoppingMutexField2.m275801d()) != null) {
                    List<ShoppingMutexField.Option> list = listM275801d;
                    ArrayList arrayList4 = new ArrayList(C41064g.m123540y(list, 10));
                    Iterator<T> it5 = list.iterator();
                    while (it5.hasNext()) {
                        m182373c4(((ShoppingMutexField.Option) it5.next()).getShoppingMutexFieldOption().getMutexOption().getShoppingSortAndFilterField(), arrayList);
                        arrayList4.add(Unit.f159932a);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x025a  */
    /* renamed from: c4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m182373c4(p813zj.ShoppingSortAndFilterField r7, java.util.List<ar2.AbstractC5120c> r8) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: or2.C58282h.m182373c4(zj.da, java.util.List):void");
    }

    @NotNull
    /* renamed from: d4 */
    public final InterfaceC53426d3<AbstractC58276b> m182374d4() {
        return this.sortAndFilterFooterState;
    }

    @NotNull
    /* renamed from: e4 */
    public final InterfaceC53426d3<SortAndFilterState> m182375e4() {
        return this.sortAndFilterState;
    }

    /* renamed from: f4 */
    public final boolean m182376f4(List<? extends InterfaceC5119b> list) {
        List<? extends InterfaceC5119b> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (((InterfaceC5119b) it.next()).getSelection() instanceof C5118a) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g4 */
    public final boolean m182377g4(List<? extends InterfaceC5119b> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC5119b) obj).getSelection() instanceof SelectedFiltersSelection) {
                arrayList.add(obj);
            }
        }
        return arrayList.size() != list.size();
    }

    /* renamed from: i4 */
    public final AbstractC58276b m182378i4(ShoppingSortAndFilterFooter bottomBar, Integer quickFilterIndex) {
        return AbstractC58276b.INSTANCE.m182311a(new AbstractC58275a.DefaultFilterFooter(bottomBar), quickFilterIndex);
    }

    /* renamed from: j4 */
    public final List<ShoppingSortAndFilterSection> m182379j4(List<ShoppingSortAndFilterSection> sections) {
        List<ShoppingSortAndFilterSection> list = sections;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (ShoppingSortAndFilterSection shoppingSortAndFilterSection : list) {
            List<ShoppingSortAndFilterSection.Field> listM275883c = shoppingSortAndFilterSection.m275883c();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM275883c, 10));
            Iterator<T> it = listM275883c.iterator();
            while (true) {
                ShoppingSelectedFiltersField shoppingSelectedFiltersFieldM276328b = null;
                if (it.hasNext()) {
                    ShoppingSortAndFilterSection.Field field = (ShoppingSortAndFilterSection.Field) it.next();
                    ShoppingSortAndFilterField shoppingSortAndFilterField = field.getShoppingSortAndFilterField();
                    ShoppingSelectedFiltersField shoppingSelectedFiltersField = field.getShoppingSortAndFilterField().getShoppingSelectedFiltersField();
                    if (shoppingSelectedFiltersField != null) {
                        ShoppingSelectedFiltersField shoppingSelectedFiltersField2 = field.getShoppingSortAndFilterField().getShoppingSelectedFiltersField();
                        Intrinsics.m123812g(shoppingSelectedFiltersField2);
                        List<ShoppingSelectedFiltersField.ShoppingSelectedFilter> listM276332e = shoppingSelectedFiltersField2.m276332e();
                        if (listM276332e == null) {
                            listM276332e = C41063f.m123527n();
                        }
                        shoppingSelectedFiltersFieldM276328b = ShoppingSelectedFiltersField.m276328b(shoppingSelectedFiltersField, null, null, null, listM276332e, null, 23, null);
                    }
                    arrayList2.add(ShoppingSortAndFilterSection.Field.m275885b(field, null, ShoppingSortAndFilterField.m275088b(shoppingSortAndFilterField, null, null, null, null, null, null, null, null, null, shoppingSelectedFiltersFieldM276328b, null, 1535, null), null, 5, null));
                }
            }
            arrayList.add(ShoppingSortAndFilterSection.m275881b(shoppingSortAndFilterSection, null, arrayList2, 1, null));
        }
        return arrayList;
    }

    /* renamed from: k4 */
    public final String m182380k4() {
        return this.quickFilterId;
    }

    /* renamed from: l4 */
    public final boolean m182381l4() {
        if (m182352C4()) {
            return true;
        }
        List<? extends AbstractC5120c> list = this.newSelections;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (AbstractC5120c abstractC5120c : list) {
            if ((abstractC5120c instanceof OptionSelection) && !((OptionSelection) abstractC5120c).getOption().getDefault()) {
                return true;
            }
            if ((abstractC5120c instanceof RangeSelection) && m182388s4(((RangeSelection) abstractC5120c).getOption())) {
                return true;
            }
            if ((abstractC5120c instanceof TextInputSelection) && m182390u4(((TextInputSelection) abstractC5120c).getField())) {
                return true;
            }
            if ((abstractC5120c instanceof StepInputSelection) && m182389t4(((StepInputSelection) abstractC5120c).getField())) {
                return true;
            }
            if ((abstractC5120c instanceof RangeTextSelection) && m182391v4(((RangeTextSelection) abstractC5120c).getOption())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m4, reason: from getter */
    public final boolean getIsDynamicFooterEnabled() {
        return this.isDynamicFooterEnabled;
    }

    /* renamed from: n4 */
    public final boolean m182383n4() {
        return !m182381l4();
    }

    @NotNull
    /* renamed from: o4 */
    public final InterfaceC53426d3<Boolean> m182384o4() {
        return this._isLoading;
    }

    /* renamed from: p4, reason: from getter */
    public final boolean getIsModalRefreshEnabled() {
        return this.isModalRefreshEnabled;
    }

    /* renamed from: q4, reason: from getter */
    public final boolean getIsModalResultCountEnabled() {
        return this.isModalResultCountEnabled;
    }

    /* renamed from: r4 */
    public final boolean m182387r4(ShoppingSelectableFilterOption option) {
        return option.getSelected() && !option.getDefault();
    }

    /* renamed from: s4 */
    public final boolean m182388s4(ShoppingRangeFilterOption option) {
        return (option.getSelected().getRangeValue().m101695g() == option.getCharacteristics().getShoppingRangeCharacteristics().m276383e() && option.getSelected().getRangeValue().m101694f() == option.getCharacteristics().getShoppingRangeCharacteristics().m276382d()) ? false : true;
    }

    /* renamed from: t4 */
    public final boolean m182389t4(ShoppingStepInputField field) {
        int value = field.getStepInput().getValue();
        Integer min = field.getStepInput().getMin();
        return min == null || value != min.intValue();
    }

    /* renamed from: u4 */
    public final boolean m182390u4(ShoppingTextInputField field) {
        String selected = field.getSelected();
        return !(selected == null || StringsKt.m130339n0(selected));
    }

    /* renamed from: v4 */
    public final boolean m182391v4(ShoppingRangeTextFilterOption option) {
        return (option.getSelected().getRangeValue().m101695g() == option.getCharacteristics().getShoppingRangeTextCharacteristics().getMin() && option.getSelected().getRangeValue().m101694f() == option.getCharacteristics().getShoppingRangeTextCharacteristics().getMax()) ? false : true;
    }

    /* renamed from: w4 */
    public final List<RangeValueInput> m182392w4(List<? extends AbstractC5120c> selections) {
        List listM123527n;
        ArrayList arrayList = new ArrayList();
        for (AbstractC5120c abstractC5120c : selections) {
            if (abstractC5120c instanceof RangeSelection) {
                RangeSelection rangeSelection = (RangeSelection) abstractC5120c;
                listM123527n = C41062e.m123518e(new RangeValueInput(rangeSelection.getOption().getSelected().getRangeValue().getId(), rangeSelection.getOption().getSelected().getRangeValue().m101694f(), rangeSelection.getOption().getSelected().getRangeValue().m101695g()));
            } else if (abstractC5120c instanceof RangeTextSelection) {
                RangeTextSelection rangeTextSelection = (RangeTextSelection) abstractC5120c;
                listM123527n = C41062e.m123518e(new RangeValueInput(rangeTextSelection.getOption().getSelected().getRangeValue().getId(), rangeTextSelection.getOption().getSelected().getRangeValue().m101694f(), rangeTextSelection.getOption().getSelected().getRangeValue().m101695g()));
            } else {
                listM123527n = C41063f.m123527n();
            }
            C41068k.m123544E(arrayList, listM123527n);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    /* renamed from: x4 */
    public final List<SelectedValueInput> m182393x4(List<? extends AbstractC5120c> selections) {
        List listM123527n;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = selections.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AbstractC5120c abstractC5120c = (AbstractC5120c) it.next();
            if (abstractC5120c instanceof OptionSelection) {
                OptionSelection optionSelection = (OptionSelection) abstractC5120c;
                listM123527n = C41062e.m123518e(new SelectedValueInput(optionSelection.getOption().getShoppingSortAndFilterOptionFields().getId(), optionSelection.getOption().getValue()));
            } else if (abstractC5120c instanceof TextInputSelection) {
                TextInputSelection textInputSelection = (TextInputSelection) abstractC5120c;
                List<ShoppingTextInputField.MultiSelection> listM276284i = textInputSelection.getField().m276284i();
                List<ShoppingTextInputField.MultiSelection> list = listM276284i;
                if (list == null || list.isEmpty()) {
                    SelectedValueInput selectedValueInput = new SelectedValueInput(textInputSelection.getField().getId(), String.valueOf(textInputSelection.getField().getSelected()));
                    String hotelId = textInputSelection.getHotelId();
                    listM123527n = C41063f.m123532s(selectedValueInput, hotelId != null ? new SelectedValueInput("hotelId", hotelId) : null);
                } else {
                    List<ShoppingTextInputField.MultiSelection> list2 = listM276284i;
                    ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
                    for (ShoppingTextInputField.MultiSelection multiSelection : list2) {
                        String id4 = textInputSelection.getField().getId();
                        String value = multiSelection.getValue();
                        if (value == null) {
                            value = "";
                        }
                        arrayList2.add(new SelectedValueInput(id4, value));
                    }
                    listM123527n = arrayList2;
                }
            } else if (abstractC5120c instanceof StepInputSelection) {
                StepInputSelection stepInputSelection = (StepInputSelection) abstractC5120c;
                String stepInputId = stepInputSelection.getField().getStepInputId();
                listM123527n = C41062e.m123518e(new SelectedValueInput(stepInputId != null ? stepInputId : "", String.valueOf(stepInputSelection.getField().getStepInput().getValue())));
            } else {
                listM123527n = C41063f.m123527n();
            }
            C41068k.m123544E(arrayList, listM123527n);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            SelectedValueInput selectedValueInput2 = (SelectedValueInput) obj;
            if (!StringsKt.m130339n0(selectedValueInput2.getId()) && !StringsKt.m130339n0(selectedValueInput2.getValue())) {
                arrayList3.add(obj);
            }
        }
        if (arrayList3.isEmpty()) {
            return null;
        }
        return arrayList3;
    }

    /* renamed from: y4 */
    public final List<RangeValueInput> m182394y4(Map<String, ? extends List<Pair<Integer, Integer>>> mappedOriginalRanges, Map<String, ? extends List<Pair<Integer, Integer>>> mappedInitialRanges, Map<String, ? extends List<Pair<Integer, Integer>>> mappedNewRanges) {
        List<Pair<Integer, Integer>> list;
        ArrayList arrayList = new ArrayList();
        Set<String> setM123637m = C41082y.m123637m(C41082y.m123637m(mappedOriginalRanges.keySet(), mappedInitialRanges.keySet()), mappedNewRanges.keySet());
        ArrayList arrayList2 = new ArrayList();
        for (String str : setM123637m) {
            Unit unit = null;
            if (mappedNewRanges.containsKey(str)) {
                List<Pair<Integer, Integer>> list2 = mappedNewRanges.get(str);
                if (list2 != null) {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        arrayList.add(new RangeValueInput(str, ((Number) pair.m122971f()).intValue(), ((Number) pair.m122970e()).intValue()));
                    }
                    unit = Unit.f159932a;
                }
            } else if (!mappedInitialRanges.containsKey(str) && (list = mappedOriginalRanges.get(str)) != null) {
                Iterator<T> it4 = list.iterator();
                while (it4.hasNext()) {
                    Pair pair2 = (Pair) it4.next();
                    arrayList.add(new RangeValueInput(str, ((Number) pair2.m122971f()).intValue(), ((Number) pair2.m122970e()).intValue()));
                }
                unit = Unit.f159932a;
            }
            if (unit != null) {
                arrayList2.add(unit);
            }
        }
        return arrayList;
    }

    /* renamed from: z4 */
    public final List<SelectedValueInput> m182395z4(Map<String, ? extends List<String>> mappedOriginalSelections, Map<String, ? extends List<String>> mappedInitialSelections, Map<String, ? extends List<String>> mappedNewSelections) {
        ArrayList arrayList = new ArrayList();
        Set<String> setM123637m = C41082y.m123637m(C41082y.m123637m(mappedOriginalSelections.keySet(), mappedInitialSelections.keySet()), mappedNewSelections.keySet());
        ArrayList arrayList2 = new ArrayList();
        for (String str : setM123637m) {
            Object objValueOf = null;
            if (mappedNewSelections.containsKey(str)) {
                List<String> list = mappedNewSelections.get(str);
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new SelectedValueInput(str, (String) it.next()));
                    }
                    objValueOf = Unit.f159932a;
                }
            } else if (!mappedInitialSelections.containsKey(str)) {
                if (Intrinsics.m123810e(str, "searchId")) {
                    UUID uuidRandomUUID = UUID.randomUUID();
                    Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
                    String string = uuidRandomUUID.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    objValueOf = Boolean.valueOf(arrayList.add(new SelectedValueInput("searchId", string)));
                } else {
                    List<String> list2 = mappedOriginalSelections.get(str);
                    if (list2 != null) {
                        Iterator<T> it4 = list2.iterator();
                        while (it4.hasNext()) {
                            arrayList.add(new SelectedValueInput(str, (String) it4.next()));
                        }
                        objValueOf = Unit.f159932a;
                    }
                }
            }
            if (objValueOf != null) {
                arrayList2.add(objValueOf);
            }
        }
        return arrayList;
    }

    public C58282h(@NotNull List<ShoppingSortAndFilterSection> sections, UiToolbar uiToolbar, @NotNull ShoppingSortAndFilterFooter bottomBar, @NotNull ShoppingSearchCriteriaInput searchCriteria, @NotNull InterfaceC74590v tracking, @NotNull AbstractC84087k0 defaultDispatcher, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, Integer num, String str, @NotNull AbstractC74583o experimentProvider, PropertySearchCriteriaInput propertySearchCriteriaInput, ProductShoppingCriteriaInput productShoppingCriteriaInput) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(bottomBar, "bottomBar");
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        this.sections = sections;
        this.searchCriteria = searchCriteria;
        this.tracking = tracking;
        this.defaultDispatcher = defaultDispatcher;
        this.isDynamicFooterEnabled = z14;
        this.isFacetCountEnabled = z15;
        this.isModalResultCountEnabled = z16;
        this.isModalRefreshEnabled = z17;
        this.isFooterProviderAvailable = z18;
        this.quickFilterIndex = num;
        this.quickFilterId = str;
        this.experimentProvider = experimentProvider;
        this.propertySearchCriteriaInput = propertySearchCriteriaInput;
        this.productShoppingCriteriaInput = productShoppingCriteriaInput;
        this.initialSelections = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: or2.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C58282h.m182337h4(this.f231851d);
            }
        });
        this.newSelections = m182367W3();
        InterfaceC53449i1<SortAndFilterState> interfaceC53449i1M167685f = C53513x2.m167685f(new SortAndFilterState(m182379j4(sections), C58278d.f231850a.m182318b(new AbstractC58284j.Default(uiToolbar), m182381l4()), m182378i4(bottomBar, num)), null, 2, null);
        this._sortAndFilterState = interfaceC53449i1M167685f;
        InterfaceC5595d0<AbstractC46506w0<ShoppingSearchCriteriaInput>> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._searchCriteriaInputFlow = interfaceC5595d0M25715b;
        InterfaceC5595d0<ShoppingSearchCriteriaInput> interfaceC5595d0M25715b2 = C5609k0.m25715b(0, 0, null, 7, null);
        this._footerUpdateSearchCriteriaFlow = interfaceC5595d0M25715b2;
        this.searchCriteriaInputFlow = C5608k.m25676a(interfaceC5595d0M25715b);
        this.footerUpdateSearchCriteriaFlow = C5608k.m25676a(interfaceC5595d0M25715b2);
        this.sortAndFilterState = interfaceC53449i1M167685f;
        this.cachedFilterActions = C41063f.m123527n();
        this._isLoading = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this.sortAndFilterFooterState = C53493s2.m167617d(new Function0() { // from class: or2.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C58282h.m182323D4(this.f231852d);
            }
        });
        this.filterAction = new Function1() { // from class: or2.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C58282h.m182336S3(this.f231853d, (InterfaceC5119b) obj);
            }
        };
    }
}
