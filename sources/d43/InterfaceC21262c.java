package d43;

import android.widget.CompoundButton;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: EGPriceAlertsViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0011\u001a\u00020\f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Ld43/c;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "", "j", "()Ljava/lang/CharSequence;", "headingText", "l", "messageText", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "setChecked", "(Z)V", "checked", "getEnabled", "enabled", "Lvt3/b;", "k", "()Lvt3/b;", "priceAlertsStatusSubject", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d43.c */
/* loaded from: classes3.dex */
public interface InterfaceC21262c extends CompoundButton.OnCheckedChangeListener {
    /* renamed from: a */
    boolean m62435a();

    boolean getEnabled();

    DrawableResource.ResIdHolder getIcon();

    /* renamed from: j */
    CharSequence m62436j();

    @NotNull
    /* renamed from: k */
    C78332b<Boolean> m62437k();

    /* renamed from: l */
    CharSequence m62438l();

    void setChecked(boolean z14);
}
