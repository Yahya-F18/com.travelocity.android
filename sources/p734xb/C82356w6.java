package p734xb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p699wb.CreditCardOneKeyCashSectionQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CreditCardOneKeyCashSectionQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/w6;", "Lma/a;", "Lwb/c0$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/c0$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/c0$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.w6 */
/* loaded from: classes12.dex */
public final class C82356w6 implements InterfaceC46460a<CreditCardOneKeyCashSectionQuery.CreditCardOneKeyCashSection> {

    /* renamed from: a */
    @NotNull
    public static final C82356w6 f339993a = new C82356w6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("backgroundImage", "cardImage", "title", "spendDescription", "footnote");

    /* renamed from: c */
    public static final int f339995c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreditCardOneKeyCashSectionQuery.CreditCardOneKeyCashSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CreditCardOneKeyCashSectionQuery.BackgroundImage backgroundImage = null;
        CreditCardOneKeyCashSectionQuery.CardImage cardImage = null;
        String strFromJson = null;
        List list = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                backgroundImage = (CreditCardOneKeyCashSectionQuery.BackgroundImage) C46463b.m146339c(C82318u6.f339885a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                cardImage = (CreditCardOneKeyCashSectionQuery.CardImage) C46463b.m146339c(C82337v6.f339938a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C82394y6.f340099a, true))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (backgroundImage == null) {
            C46471f.m146418a(reader, "backgroundImage");
            throw new KotlinNothingValueException();
        }
        if (cardImage == null) {
            C46471f.m146418a(reader, "cardImage");
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "title");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new CreditCardOneKeyCashSectionQuery.CreditCardOneKeyCashSection(backgroundImage, cardImage, strFromJson, list, strFromJson2);
        }
        C46471f.m146418a(reader, "footnote");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CreditCardOneKeyCashSectionQuery.CreditCardOneKeyCashSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("backgroundImage");
        C46463b.m146339c(C82318u6.f339885a, true).toJson(writer, customScalarAdapters, value.getBackgroundImage());
        writer.mo193593r0("cardImage");
        C46463b.m146339c(C82337v6.f339938a, true).toJson(writer, customScalarAdapters, value.getCardImage());
        writer.mo193593r0("title");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("spendDescription");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C82394y6.f340099a, true))).toJson(writer, customScalarAdapters, value.m248256d());
        writer.mo193593r0("footnote");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getFootnote());
    }
}
