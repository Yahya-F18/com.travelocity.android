package md2;

import androidx.view.AbstractC4086d1;
import cd2.AbstractC7918j1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: NeighborhoodBottomSheetViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B6\u0012#\b\u0002\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R2\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010'\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Lmd2/c0;", "Landroidx/lifecycle/d1;", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", "", "carouselSize", "<init>", "(Lkotlin/jvm/functions/Function1;I)V", "t3", "()V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "id", "s3", "(ILjava/lang/String;)V", "d", "Lkotlin/jvm/functions/Function1;", "getInteraction", "()Lkotlin/jvm/functions/Function1;", "e", "I", "q3", "()I", "Ln0/i1;", PhoneLaunchActivity.TAG, "Ln0/i1;", "r3", "()Ln0/i1;", "selectedCardIndex", "g", "Ljava/lang/String;", "getSelectedNeighborhoodId", "()Ljava/lang/String;", "setSelectedNeighborhoodId", "(Ljava/lang/String;)V", "selectedNeighborhoodId", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md2.c0 */
/* loaded from: classes19.dex */
public final class C52044c0 extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<AbstractC7918j1, Unit> interaction;

    /* renamed from: e, reason: from kotlin metadata */
    public final int carouselSize;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Integer> selectedCardIndex;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public String selectedNeighborhoodId;

    /* JADX WARN: Multi-variable type inference failed */
    public C52044c0() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: p3 */
    public static final Unit m163731p3(AbstractC7918j1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: q3, reason: from getter */
    public final int getCarouselSize() {
        return this.carouselSize;
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC53449i1<Integer> m163733r3() {
        return this.selectedCardIndex;
    }

    /* renamed from: s3 */
    public final void m163734s3(int index, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.selectedCardIndex.setValue(Integer.valueOf(index));
        this.selectedNeighborhoodId = id4;
    }

    /* renamed from: t3 */
    public final void m163735t3() {
        if (this.selectedCardIndex.getValue().intValue() != -1) {
            Function1<AbstractC7918j1, Unit> function1 = this.interaction;
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            function1.invoke(new AbstractC7918j1.w(companion.m146519c(new ShoppingSearchCriteriaInput(null, null, null, null, companion.m146519c(C41063f.m123530q(new SelectedValueInput("regionId", this.selectedNeighborhoodId), new SelectedValueInput(Constants.HOTEL_FILTER_EXPLORE_REGION_ID, this.selectedNeighborhoodId))), 15, null))));
        }
    }

    public /* synthetic */ C52044c0(Function1 function1, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? new Function1() { // from class: md2.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C52044c0.m163731p3((AbstractC7918j1) obj);
            }
        } : function1, (i15 & 2) != 0 ? 0 : i14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C52044c0(@NotNull Function1<? super AbstractC7918j1, Unit> interaction, int i14) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.interaction = interaction;
        this.carouselSize = i14;
        this.selectedCardIndex = C53513x2.m167685f(-1, null, 2, null);
        this.selectedNeighborhoodId = "";
    }
}
