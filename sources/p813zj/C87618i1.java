package p813zj;

import com.appsflyer.AdRevenueScheme;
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
import md0.ak2;
import md0.dq1;
import md0.xx1;
import md0.zl2;
import nd0.C54041bn;
import nd0.C54440mj;
import nd0.C54591qm;
import nd0.C54882yh;
import org.jetbrains.annotations.NotNull;
import p813zj.InsurtechPrimingCarListingCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InsurtechPrimingCarListingCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzj/i1;", "Lma/a;", "Lzj/f1$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzj/f1$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzj/f1$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.i1 */
/* loaded from: classes13.dex */
public final class C87618i1 implements InterfaceC46460a<InsurtechPrimingCarListingCard.PlacementContext> {

    /* renamed from: a */
    @NotNull
    public static final C87618i1 f362854a = new C87618i1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "lob", "packageType", "path", AdRevenueScheme.PLACEMENT);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsurtechPrimingCarListingCard.PlacementContext fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        xx1 xx1VarFromJson = null;
        ak2 ak2Var = null;
        zl2 zl2VarFromJson = null;
        dq1 dq1Var = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                xx1VarFromJson = C54440mj.f216839a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                ak2Var = (ak2) C46463b.m146338b(C54591qm.f216991a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                zl2VarFromJson = C54041bn.f216429a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                dq1Var = (dq1) C46463b.m146338b(C54882yh.f217282a).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (xx1VarFromJson == null) {
            C46471f.m146418a(reader, "lob");
            throw new KotlinNothingValueException();
        }
        if (zl2VarFromJson != null) {
            return new InsurtechPrimingCarListingCard.PlacementContext(strFromJson, xx1VarFromJson, ak2Var, zl2VarFromJson, dq1Var);
        }
        C46471f.m146418a(reader, "path");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsurtechPrimingCarListingCard.PlacementContext value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("lob");
        C54440mj.f216839a.toJson(writer, customScalarAdapters, value.getLob());
        writer.mo193593r0("packageType");
        C46463b.m146338b(C54591qm.f216991a).toJson(writer, customScalarAdapters, value.getPackageType());
        writer.mo193593r0("path");
        C54041bn.f216429a.toJson(writer, customScalarAdapters, value.getPath());
        writer.mo193593r0(AdRevenueScheme.PLACEMENT);
        C46463b.m146338b(C54882yh.f217282a).toJson(writer, customScalarAdapters, value.getPlacement());
    }
}
