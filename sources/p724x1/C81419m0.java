package p724x1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p033b2.C5869b;

/* compiled from: TextMeasurer.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lx1/m0;", "", "", "capacity", "<init>", "(I)V", "Lx1/n0;", Element.JSON_PROPERTY_KEY, "Lx1/o0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/n0;)Lx1/o0;", "value", "b", "(Lx1/n0;Lx1/o0;)Lx1/o0;", "Lb2/b;", "Lx1/g;", "Lb2/b;", "lruCache", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x1.m0 */
/* loaded from: classes.dex */
public final class C81419m0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C5869b<C81406g, TextLayoutResult> lruCache;

    public C81419m0(int i14) {
        this.lruCache = new C5869b<>(i14);
    }

    /* renamed from: a */
    public final TextLayoutResult m257669a(@NotNull TextLayoutInput key) {
        TextLayoutResult textLayoutResultM26505d = this.lruCache.m26505d(new C81406g(key));
        if (textLayoutResultM26505d == null || textLayoutResultM26505d.getMultiParagraph().getIntrinsics().mo77984a()) {
            return null;
        }
        return textLayoutResultM26505d;
    }

    /* renamed from: b */
    public final TextLayoutResult m257670b(@NotNull TextLayoutInput key, @NotNull TextLayoutResult value) {
        return this.lruCache.m26506e(new C81406g(key), value);
    }
}
