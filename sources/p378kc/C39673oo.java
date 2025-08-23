package p378kc;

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
import p378kc.AffiliatesSpannableExpandoTextFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesSpannableExpandoTextFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/oo;", "Lma/a;", "Lkc/no;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/no;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/no;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.oo */
/* loaded from: classes12.dex */
public final class C39673oo implements InterfaceC46460a<AffiliatesSpannableExpandoTextFragment> {

    /* renamed from: a */
    @NotNull
    public static final C39673oo f154072a = new C39673oo();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("collapseAction", "expandAction", "expandedText", "textControl");

    /* renamed from: c */
    public static final int f154074c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesSpannableExpandoTextFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesSpannableExpandoTextFragment.CollapseAction collapseAction = null;
        AffiliatesSpannableExpandoTextFragment.ExpandAction expandAction = null;
        List listFromJson = null;
        AffiliatesSpannableExpandoTextFragment.TextControl textControl = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                collapseAction = (AffiliatesSpannableExpandoTextFragment.CollapseAction) C46463b.m146339c(C39710po.f154218a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                expandAction = (AffiliatesSpannableExpandoTextFragment.ExpandAction) C46463b.m146339c(C39747qo.f154380a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C39784ro.f154543a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                textControl = (AffiliatesSpannableExpandoTextFragment.TextControl) C46463b.m146339c(C39821so.f154694a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (collapseAction == null) {
            C46471f.m146418a(reader, "collapseAction");
            throw new KotlinNothingValueException();
        }
        if (expandAction == null) {
            C46471f.m146418a(reader, "expandAction");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "expandedText");
            throw new KotlinNothingValueException();
        }
        if (textControl != null) {
            return new AffiliatesSpannableExpandoTextFragment(collapseAction, expandAction, listFromJson, textControl);
        }
        C46471f.m146418a(reader, "textControl");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesSpannableExpandoTextFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("collapseAction");
        C46463b.m146339c(C39710po.f154218a, true).toJson(writer, customScalarAdapters, value.getCollapseAction());
        writer.mo193593r0("expandAction");
        C46463b.m146339c(C39747qo.f154380a, true).toJson(writer, customScalarAdapters, value.getExpandAction());
        writer.mo193593r0("expandedText");
        C46463b.m146337a(C46463b.m146339c(C39784ro.f154543a, true)).toJson(writer, customScalarAdapters, value.m118661c());
        writer.mo193593r0("textControl");
        C46463b.m146339c(C39821so.f154694a, true).toJson(writer, customScalarAdapters, value.getTextControl());
    }
}
