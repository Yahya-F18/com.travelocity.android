package z43;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.egcomponents.C9494R;
import com.expedia.android.design.extensions.ImageViewExtensionsKt;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import n33.C53661c;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGTripsTextViewHolder.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u000f\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001b\u0010\u0013\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lz43/a;", "Lj23/o;", "Lz43/c;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lz43/c;)V", "Landroid/widget/ImageView;", "d", "Lkotlin/properties/ReadOnlyProperty;", "()Landroid/widget/ImageView;", "graphic", "Landroid/widget/TextView;", "e", "()Landroid/widget/TextView;", TextNodeElement.JSON_PROPERTY_TEXT, "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z43.a */
/* loaded from: classes3.dex */
public final class C86839a extends AbstractC36073o<InterfaceC86841c> {

    /* renamed from: f */
    public static final /* synthetic */ KProperty<Object>[] f358526f = {Reflection.m123848l(new PropertyReference1Impl(C86839a.class, "graphic", "getGraphic()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(C86839a.class, TextNodeElement.JSON_PROPERTY_TEXT, "getText()Landroid/widget/TextView;", 0))};

    /* renamed from: g */
    public static final int f358527g = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty graphic;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C86839a(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.graphic = KotterKnifeKt.bindView(this, C9494R.id.eg_trips_text_graphic);
        this.text = KotterKnifeKt.bindView(this, C9494R.id.eg_trips_text_message);
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC86841c viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        TextViewExtensionsKt.setTextAndVisibility(m272571e(), viewModel.getText());
        DrawableResource graphic = viewModel.getGraphic();
        if (graphic instanceof DrawableResource.UrlHolder) {
            DrawableResource.UrlHolder urlHolder = (DrawableResource.UrlHolder) graphic;
            C53661c.f214985a.create(m272570d()).m35227r(urlHolder.getUrl()).m35217z0(m272570d());
            m272570d().setContentDescription(urlHolder.getContentDescription());
        } else {
            if (!(graphic instanceof DrawableResource.ResIdHolder)) {
                m272570d().setVisibility(8);
                return;
            }
            DrawableResource.ResIdHolder resIdHolder = (DrawableResource.ResIdHolder) graphic;
            ImageViewExtensionsKt.setImageResourceAndVisibility(m272570d(), Integer.valueOf(resIdHolder.getId()));
            m272570d().setContentDescription(resIdHolder.getContentDescription());
        }
    }

    /* renamed from: d */
    public final ImageView m272570d() {
        return (ImageView) this.graphic.getValue(this, f358526f[0]);
    }

    /* renamed from: e */
    public final TextView m272571e() {
        return (TextView) this.text.getValue(this, f358526f[1]);
    }
}
