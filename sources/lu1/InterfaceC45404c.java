package lu1;

import ad3.EGDSRadioButtonAttributes;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ju1.RadioButtonAttributes;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RadioGroupProperties.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\r"}, m122960d2 = {"Llu1/c;", "", "", "q", "()Ljava/lang/String;", "", "Lju1/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", OTUXParamsKeys.OT_UX_BUTTONS, "Lad3/a;", "l", "buttonAttributes", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lu1.c */
/* loaded from: classes18.dex */
public interface InterfaceC45404c {

    /* compiled from: RadioGroupProperties.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lu1.c$a */
    public static final class a {
        @NotNull
        /* renamed from: a */
        public static List<EGDSRadioButtonAttributes> m143182a(@NotNull InterfaceC45404c interfaceC45404c) {
            List<RadioButtonAttributes> listMo114319c = interfaceC45404c.mo114319c();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listMo114319c, 10));
            Iterator<T> it = listMo114319c.iterator();
            while (it.hasNext()) {
                arrayList.add(((RadioButtonAttributes) it.next()).getEgdsRadioButtonAttributes());
            }
            return arrayList;
        }
    }

    @NotNull
    /* renamed from: c */
    List<RadioButtonAttributes> mo114319c();

    @NotNull
    /* renamed from: l */
    List<EGDSRadioButtonAttributes> mo114320l();

    @NotNull
    /* renamed from: q */
    String mo114321q();
}
