package sg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import p166d2.InterfaceC21154h0;
import p166d2.TransformedText;
import p724x1.C81400d;

/* compiled from: DynamicCreditCardVisualTransformation.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Lkotlin/text/Regex;", "pattern", "Ld2/z0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d;Lkotlin/text/Regex;)Ld2/z0;", "secure-payment-fields_productionRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sg1.c */
/* loaded from: classes17.dex */
public final class C68671c {

    /* compiled from: DynamicCreditCardVisualTransformation.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, m122960d2 = {"sg1/c$a", "Ld2/h0;", "", "offset", "b", "(I)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "secure-payment-fields_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: sg1.c$a */
    public static final class a implements InterfaceC21154h0 {

        /* renamed from: b */
        public final /* synthetic */ List<String> f275185b;

        /* renamed from: c */
        public final /* synthetic */ C81400d f275186c;

        public a(List<String> list, C81400d c81400d) {
            this.f275185b = list;
            this.f275186c = c81400d;
        }

        @Override // p166d2.InterfaceC21154h0
        /* renamed from: a */
        public int mo9797a(int offset) {
            return offset <= this.f275185b.size() ? offset : C41123b.m123974l(C41123b.m123969g(offset - (this.f275185b.size() - 3), 0), this.f275186c.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String().length());
        }

        @Override // p166d2.InterfaceC21154h0
        /* renamed from: b */
        public int mo9798b(int offset) {
            return offset <= this.f275185b.size() + (-1) ? offset : C41123b.m123969g(offset + (this.f275185b.size() - 1), 0);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final TransformedText m214675a(@NotNull C81400d text, @NotNull Regex pattern) {
        List listM123527n;
        MatchResult.Destructured destructuredMo130231a;
        List<String> listM130237b;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        MatchResult matchResultM130252g = pattern.m130252g(text);
        if (matchResultM130252g == null || (destructuredMo130231a = matchResultM130252g.mo130231a()) == null || (listM130237b = destructuredMo130231a.m130237b()) == null) {
            listM123527n = C41063f.m123527n();
        } else {
            listM123527n = new ArrayList();
            for (Object obj : listM130237b) {
                if (((String) obj).length() > 0) {
                    listM123527n.add(obj);
                }
            }
        }
        return new TransformedText(new C81400d(CollectionsKt.m123302E0(listM123527n, " ", null, null, 0, null, null, 62, null), null, null, 6, null), new a(listM123527n, text));
    }
}
