package b53;

import com.expedia.bookings.data.DrawableResource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.InterfaceC7551p;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGTypographyViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\r\u001a\u0004\u0018\u00010\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lb53/n;", "Lc53/p;", "Lb53/a;", "getBaseStyle", "()Lb53/a;", "baseStyle", "", "getText", "()Ljava/lang/CharSequence;", TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "", "getListPosition", "()Ljava/lang/Integer;", "listPosition", "", "getContentDescription", "()Ljava/lang/String;", "contentDescription", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b53.n */
/* loaded from: classes3.dex */
public interface InterfaceC6057n extends InterfaceC7551p {

    /* compiled from: EGTypographyViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b53.n$a */
    public static final class a {
        /* renamed from: a */
        public static String m26873a(@NotNull InterfaceC6057n interfaceC6057n) {
            return null;
        }
    }

    @NotNull
    EnumC6044a getBaseStyle();

    String getContentDescription();

    DrawableResource.ResIdHolder getIcon();

    Integer getListPosition();

    @NotNull
    CharSequence getText();
}
