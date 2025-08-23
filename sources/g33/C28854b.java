package g33;

import android.view.View;
import android.widget.TextView;
import com.egcomponents.C9494R;
import com.expedia.android.design.component.UDSPriceLockup;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g33.AbstractC28853a;
import j23.AbstractC36073o;
import kotlin.C7544i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGFlightBargainFareCardViewHolder.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u000b\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013¨\u0006\u001d"}, m122960d2 = {"Lg33/b;", "Lj23/o;", "Lg33/d;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lg33/d;)V", "d", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Landroid/widget/TextView;", "e", "Lkotlin/properties/ReadOnlyProperty;", "getHeading", "()Landroid/widget/TextView;", "heading", PhoneLaunchActivity.TAG, "body", "Lcom/expedia/android/design/component/UDSPriceLockup;", "g", "()Lcom/expedia/android/design/component/UDSPriceLockup;", "bargainFarePriceImportant", "h", "bargainFarePriceStandard", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g33.b */
/* loaded from: classes3.dex */
public final class C28854b extends AbstractC36073o<InterfaceViewOnClickListenerC28856d> {

    /* renamed from: i */
    public static final /* synthetic */ KProperty<Object>[] f107020i = {Reflection.m123848l(new PropertyReference1Impl(C28854b.class, "heading", "getHeading()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(C28854b.class, "body", "getBody()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(C28854b.class, "bargainFarePriceImportant", "getBargainFarePriceImportant()Lcom/expedia/android/design/component/UDSPriceLockup;", 0)), Reflection.m123848l(new PropertyReference1Impl(C28854b.class, "bargainFarePriceStandard", "getBargainFarePriceStandard()Landroid/widget/TextView;", 0))};

    /* renamed from: j */
    public static final int f107021j = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty heading;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty body;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty bargainFarePriceImportant;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty bargainFarePriceStandard;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28854b(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.heading = KotterKnifeKt.bindView(this, C9494R.id.bargainFareHeading);
        this.body = KotterKnifeKt.bindView(this, C9494R.id.bargainFareDesc);
        this.bargainFarePriceImportant = KotterKnifeKt.bindView(this, C9494R.id.bargainFarePriceImportant);
        this.bargainFarePriceStandard = KotterKnifeKt.bindView(this, C9494R.id.bargainFarePriceStandard);
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceViewOnClickListenerC28856d viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        getHeading().setText(viewModel.getHeading());
        m85931f().setText(viewModel.getBody());
        AbstractC28853a abstractC28853aM85933D = viewModel.m85933D();
        if (abstractC28853aM85933D instanceof AbstractC28853a.b) {
            m85929d().setVisibility(8);
            TextViewExtensionsKt.setTextAndVisibility(m85930e(), ((AbstractC28853a.b) abstractC28853aM85933D).getData());
        } else if (abstractC28853aM85933D instanceof AbstractC28853a.a) {
            m85930e().setVisibility(8);
            UDSPriceLockup uDSPriceLockupM85929d = m85929d();
            ((AbstractC28853a.a) abstractC28853aM85933D).m85926a();
            C7544i.m31528a(uDSPriceLockupM85929d, null);
        }
        this.view.setContentDescription(viewModel.getContentDescription());
        this.view.setOnClickListener(viewModel);
    }

    /* renamed from: d */
    public final UDSPriceLockup m85929d() {
        return (UDSPriceLockup) this.bargainFarePriceImportant.getValue(this, f107020i[2]);
    }

    /* renamed from: e */
    public final TextView m85930e() {
        return (TextView) this.bargainFarePriceStandard.getValue(this, f107020i[3]);
    }

    /* renamed from: f */
    public final TextView m85931f() {
        return (TextView) this.body.getValue(this, f107020i[1]);
    }

    public final TextView getHeading() {
        return (TextView) this.heading.getValue(this, f107020i[0]);
    }
}
