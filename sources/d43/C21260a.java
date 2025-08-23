package d43;

import android.view.View;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import com.egcomponents.C9494R;
import com.expedia.android.design.extensions.ImageViewExtensionsKt;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import zs3.InterfaceC88517g;

/* compiled from: EGPriceAlertsViewHolder.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0015\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u000f\u0010\u0012R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001e\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0010\u001a\u0004\b\u0014\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Ld43/a;", "Lj23/o;", "Ld43/c;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "viewModel", "", "d", "(Ld43/c;)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Landroid/widget/TextView;", "e", "Lkotlin/properties/ReadOnlyProperty;", "getHeading", "()Landroid/widget/TextView;", "heading", PhoneLaunchActivity.TAG, GrowthMobileProviderImpl.MESSAGE, "Landroid/widget/ImageView;", "g", "getIcon", "()Landroid/widget/ImageView;", IconElement.JSON_PROPERTY_ICON, "Landroid/widget/Switch;", "h", "()Landroid/widget/Switch;", "toggle", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d43.a */
/* loaded from: classes3.dex */
public final class C21260a extends AbstractC36073o<InterfaceC21262c> {

    /* renamed from: i */
    public static final /* synthetic */ KProperty<Object>[] f73282i = {Reflection.m123848l(new PropertyReference1Impl(C21260a.class, "heading", "getHeading()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(C21260a.class, GrowthMobileProviderImpl.MESSAGE, "getMessage()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(C21260a.class, IconElement.JSON_PROPERTY_ICON, "getIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(C21260a.class, "toggle", "getToggle()Landroid/widget/Switch;", 0))};

    /* renamed from: j */
    public static final int f73283j = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty heading;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty message;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty icon;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty toggle;

    /* compiled from: EGPriceAlertsViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d43.a$a */
    public static final class a<T> implements InterfaceC88517g {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC21262c f73289d;

        /* renamed from: e */
        public final /* synthetic */ C21260a f73290e;

        public a(InterfaceC21262c interfaceC21262c, C21260a c21260a) {
            this.f73289d = interfaceC21262c;
            this.f73290e = c21260a;
        }

        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean bool) {
            if (Intrinsics.m123810e(Boolean.valueOf(this.f73289d.m62435a()), bool)) {
                return;
            }
            this.f73289d.setChecked(bool.booleanValue());
            this.f73290e.m62432f().setChecked(bool.booleanValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21260a(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.heading = KotterKnifeKt.bindView(this, C9494R.id.price_alert_heading);
        this.message = KotterKnifeKt.bindView(this, C9494R.id.price_alert_message);
        this.icon = KotterKnifeKt.bindView(this, C9494R.id.price_alert_icon);
        this.toggle = KotterKnifeKt.bindView(this, C9494R.id.price_alert_toggle);
    }

    private final TextView getHeading() {
        return (TextView) this.heading.getValue(this, f73282i[0]);
    }

    private final ImageView getIcon() {
        return (ImageView) this.icon.getValue(this, f73282i[2]);
    }

    @Override // j23.AbstractC36073o
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC21262c viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        TextViewExtensionsKt.setTextAndVisibility(getHeading(), viewModel.m62436j());
        TextViewExtensionsKt.setTextAndVisibility(m62431e(), viewModel.m62438l());
        ImageView icon = getIcon();
        DrawableResource.ResIdHolder icon2 = viewModel.getIcon();
        ImageViewExtensionsKt.setImageResourceAndVisibility(icon, icon2 != null ? Integer.valueOf(icon2.getId()) : null);
        m62432f().setChecked(viewModel.m62435a());
        m62432f().setEnabled(viewModel.getEnabled());
        m62432f().setOnCheckedChangeListener(viewModel);
        viewModel.m62437k().subscribe(new a(viewModel, this));
    }

    /* renamed from: e */
    public final TextView m62431e() {
        return (TextView) this.message.getValue(this, f73282i[1]);
    }

    /* renamed from: f */
    public final Switch m62432f() {
        return (Switch) this.toggle.getValue(this, f73282i[3]);
    }
}
