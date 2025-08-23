package xj0;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.android.core.template.models.TemplateRequestInput;
import com.p063eg.android.core.template.models.TemplateState;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TemplateDataProvider.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J?\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lxj0/d;", "", "Lxj0/a;", "cachePolicy", "Lcom/eg/android/core/template/models/TemplateRequestInput;", "templateRequestInput", "", "", "additionalHeaders", "Law3/i;", "Lcom/eg/android/core/template/models/TemplateState;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxj0/a;Lcom/eg/android/core/template/models/TemplateRequestInput;Ljava/util/Map;)Law3/i;", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xj0.d */
/* loaded from: classes17.dex */
public interface InterfaceC83041d {

    /* compiled from: TemplateDataProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xj0.d$a */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static /* synthetic */ InterfaceC5604i m262182a(InterfaceC83041d interfaceC83041d, EnumC83038a enumC83038a, TemplateRequestInput templateRequestInput, Map map, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetch");
            }
            if ((i14 & 1) != 0) {
                enumC83038a = EnumC83038a.f342674d;
            }
            if ((i14 & 4) != 0) {
                map = null;
            }
            return interfaceC83041d.mo262181a(enumC83038a, templateRequestInput, map);
        }
    }

    @NotNull
    /* renamed from: a */
    InterfaceC5604i<TemplateState> mo262181a(@NotNull EnumC83038a cachePolicy, @NotNull TemplateRequestInput templateRequestInput, Map<String, String> additionalHeaders);
}
