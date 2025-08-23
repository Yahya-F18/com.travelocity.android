package dn2;

import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import bn2.EnumC6753b;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import en2.AbstractC25284i;
import en2.C25282g;
import en2.ProductReviewsOverlayState;
import en2.TranslatedReview;
import f00.ProductReviews;
import java.util.List;
import kotlin.Metadata;
import ma.AbstractC46506w0;
import md0.ProductIdentifierInput;
import org.jetbrains.annotations.NotNull;
import p401l7.C43175l0;

/* compiled from: ProductReviewsViewModel.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0002H&¢\u0006\u0004\b\u001a\u0010\u0004J3\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b#\u0010$R\u001c\u0010*\u001a\u00020%8&@&X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020,0+8&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R \u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020201008&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u001a\u00108\u001a\b\u0012\u0004\u0012\u000206008&X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u00104¨\u00069"}, m122960d2 = {"Ldn2/q0;", "", "", "a0", "()V", "Lmd0/jx2;", "productIdentifierInput", "P", "(Lmd0/jx2;)V", "V1", "", "Lbn2/b;", "B0", "()Ljava/util/List;", "Len2/i;", "action", "M", "(Len2/i;)V", "", "reviewId", "productId", "Lma/w0;", "targetLocale", "analyticsPayload", "J0", "(Ljava/lang/String;Ljava/lang/String;Lma/w0;Ljava/lang/String;)V", "dispose", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "reviewPresentedEventPayload", "reviewsViewedEventPayload", "O2", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "C", "(Ljava/lang/String;)V", "D0", "(Lmd0/jx2;)Lmd0/jx2;", "Len2/g;", "q", "()Len2/g;", "setProductReviewsListUseCase", "(Len2/g;)V", "productReviewsListUseCase", "Law3/i0;", "Len2/m;", "Q1", "()Law3/i0;", "translations", "Law3/s0;", "Ll7/l0;", "Lf00/f0$a;", "U1", "()Law3/s0;", "reviewsData", "Len2/h;", "G0", "productReviewsOverlayState", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn2.q0 */
/* loaded from: classes2.dex */
public interface InterfaceC22809q0 {
    @NotNull
    /* renamed from: B0 */
    List<EnumC6753b> mo66849B0();

    /* renamed from: C */
    void mo66850C(String reviewsViewedEventPayload);

    @NotNull
    /* renamed from: D0 */
    ProductIdentifierInput mo66851D0(@NotNull ProductIdentifierInput productIdentifierInput);

    @NotNull
    /* renamed from: G0 */
    InterfaceC5625s0<ProductReviewsOverlayState> mo66852G0();

    /* renamed from: J0 */
    void mo66853J0(@NotNull String reviewId, @NotNull String productId, @NotNull AbstractC46506w0<String> targetLocale, String analyticsPayload);

    /* renamed from: M */
    void mo66854M(@NotNull AbstractC25284i action);

    /* renamed from: O2 */
    void mo66855O2(int index, @NotNull String reviewId, String reviewPresentedEventPayload, String reviewsViewedEventPayload);

    /* renamed from: P */
    void mo66856P(@NotNull ProductIdentifierInput productIdentifierInput);

    @NotNull
    /* renamed from: Q1 */
    InterfaceC5605i0<TranslatedReview> mo66857Q1();

    @NotNull
    /* renamed from: U1 */
    InterfaceC5625s0<C43175l0<ProductReviews.Detail>> mo66858U1();

    /* renamed from: V1 */
    void mo66859V1(@NotNull ProductIdentifierInput productIdentifierInput);

    /* renamed from: a0 */
    void mo66860a0();

    void dispose();

    @NotNull
    /* renamed from: q */
    C25282g mo66861q();
}
