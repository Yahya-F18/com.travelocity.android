package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyMarketingInfoInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001B\u009f\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u0002\u0012\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u0002\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0002\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b*\u0010)R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b+\u0010)R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b,\u0010)R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b-\u0010)R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b.\u0010(\u001a\u0004\b.\u0010)R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b/\u0010(\u001a\u0004\b/\u0010)R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b0\u0010(\u001a\u0004\b0\u0010)R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b1\u0010(\u001a\u0004\b1\u0010)R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b2\u0010(\u001a\u0004\b2\u0010)R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b3\u0010(\u001a\u0004\b3\u0010)R\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b4\u0010(\u001a\u0004\b4\u0010)R%\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u00028\u0006¢\u0006\f\n\u0004\b5\u0010(\u001a\u0004\b5\u0010)R%\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u00028\u0006¢\u0006\f\n\u0004\b6\u0010(\u001a\u0004\b6\u0010)R\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00028\u0006¢\u0006\f\n\u0004\b7\u0010(\u001a\u0004\b7\u0010)R\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b8\u0010(\u001a\u0004\b8\u0010)R\u001f\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b9\u0010(\u001a\u0004\b9\u0010)R\u001f\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b:\u0010(\u001a\u0004\b:\u0010)R\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b;\u0010(\u001a\u0004\b;\u0010)R\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b<\u0010(\u001a\u0004\b<\u0010)R\u001f\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b=\u0010(\u001a\u0004\b=\u0010)R\u001f\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b>\u0010(\u001a\u0004\b>\u0010)¨\u0006?"}, m122960d2 = {"Lmd0/q13;", "", "Lma/w0;", "", "affcid", "afflid", "afmcid", "brandcid", "emlcid", "emldtl", "gclid", "icmcid", "icmdtl", "k_user_id", "kword", "lnkloc", "", "Lmd0/r13;", "marketingChannels", "marketingPrices", "", ShoppingDeeplinkValues.PARAMS_MCTC, Constants.AFFILIATE_MDPCID_PARAM, "mdpdtl", "olacid", "oladtl", "semcid", "semdtl", "seocid", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.q13, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PropertyMarketingInfoInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> affcid;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> afflid;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> afmcid;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> brandcid;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> emlcid;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> emldtl;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> gclid;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> icmcid;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> icmdtl;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> k_user_id;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> kword;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> lnkloc;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<PropertyMarketingTagInput>> marketingChannels;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<PropertyMarketingTagInput>> marketingPrices;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> mctc;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> mdpcid;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> mdpdtl;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> olacid;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> oladtl;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> semcid;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> semdtl;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> seocid;

    public PropertyMarketingInfoInput() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m155935a() {
        return this.affcid;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m155936b() {
        return this.afflid;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m155937c() {
        return this.afmcid;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m155938d() {
        return this.brandcid;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m155939e() {
        return this.emlcid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyMarketingInfoInput)) {
            return false;
        }
        PropertyMarketingInfoInput propertyMarketingInfoInput = (PropertyMarketingInfoInput) other;
        return Intrinsics.m123810e(this.affcid, propertyMarketingInfoInput.affcid) && Intrinsics.m123810e(this.afflid, propertyMarketingInfoInput.afflid) && Intrinsics.m123810e(this.afmcid, propertyMarketingInfoInput.afmcid) && Intrinsics.m123810e(this.brandcid, propertyMarketingInfoInput.brandcid) && Intrinsics.m123810e(this.emlcid, propertyMarketingInfoInput.emlcid) && Intrinsics.m123810e(this.emldtl, propertyMarketingInfoInput.emldtl) && Intrinsics.m123810e(this.gclid, propertyMarketingInfoInput.gclid) && Intrinsics.m123810e(this.icmcid, propertyMarketingInfoInput.icmcid) && Intrinsics.m123810e(this.icmdtl, propertyMarketingInfoInput.icmdtl) && Intrinsics.m123810e(this.k_user_id, propertyMarketingInfoInput.k_user_id) && Intrinsics.m123810e(this.kword, propertyMarketingInfoInput.kword) && Intrinsics.m123810e(this.lnkloc, propertyMarketingInfoInput.lnkloc) && Intrinsics.m123810e(this.marketingChannels, propertyMarketingInfoInput.marketingChannels) && Intrinsics.m123810e(this.marketingPrices, propertyMarketingInfoInput.marketingPrices) && Intrinsics.m123810e(this.mctc, propertyMarketingInfoInput.mctc) && Intrinsics.m123810e(this.mdpcid, propertyMarketingInfoInput.mdpcid) && Intrinsics.m123810e(this.mdpdtl, propertyMarketingInfoInput.mdpdtl) && Intrinsics.m123810e(this.olacid, propertyMarketingInfoInput.olacid) && Intrinsics.m123810e(this.oladtl, propertyMarketingInfoInput.oladtl) && Intrinsics.m123810e(this.semcid, propertyMarketingInfoInput.semcid) && Intrinsics.m123810e(this.semdtl, propertyMarketingInfoInput.semdtl) && Intrinsics.m123810e(this.seocid, propertyMarketingInfoInput.seocid);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<String> m155940f() {
        return this.emldtl;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<String> m155941g() {
        return this.gclid;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<String> m155942h() {
        return this.icmcid;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((this.affcid.hashCode() * 31) + this.afflid.hashCode()) * 31) + this.afmcid.hashCode()) * 31) + this.brandcid.hashCode()) * 31) + this.emlcid.hashCode()) * 31) + this.emldtl.hashCode()) * 31) + this.gclid.hashCode()) * 31) + this.icmcid.hashCode()) * 31) + this.icmdtl.hashCode()) * 31) + this.k_user_id.hashCode()) * 31) + this.kword.hashCode()) * 31) + this.lnkloc.hashCode()) * 31) + this.marketingChannels.hashCode()) * 31) + this.marketingPrices.hashCode()) * 31) + this.mctc.hashCode()) * 31) + this.mdpcid.hashCode()) * 31) + this.mdpdtl.hashCode()) * 31) + this.olacid.hashCode()) * 31) + this.oladtl.hashCode()) * 31) + this.semcid.hashCode()) * 31) + this.semdtl.hashCode()) * 31) + this.seocid.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<String> m155943i() {
        return this.icmdtl;
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<String> m155944j() {
        return this.k_user_id;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC46506w0<String> m155945k() {
        return this.kword;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC46506w0<String> m155946l() {
        return this.lnkloc;
    }

    @NotNull
    /* renamed from: m */
    public final AbstractC46506w0<List<PropertyMarketingTagInput>> m155947m() {
        return this.marketingChannels;
    }

    @NotNull
    /* renamed from: n */
    public final AbstractC46506w0<List<PropertyMarketingTagInput>> m155948n() {
        return this.marketingPrices;
    }

    @NotNull
    /* renamed from: o */
    public final AbstractC46506w0<Integer> m155949o() {
        return this.mctc;
    }

    @NotNull
    /* renamed from: p */
    public final AbstractC46506w0<String> m155950p() {
        return this.mdpcid;
    }

    @NotNull
    /* renamed from: q */
    public final AbstractC46506w0<String> m155951q() {
        return this.mdpdtl;
    }

    @NotNull
    /* renamed from: r */
    public final AbstractC46506w0<String> m155952r() {
        return this.olacid;
    }

    @NotNull
    /* renamed from: s */
    public final AbstractC46506w0<String> m155953s() {
        return this.oladtl;
    }

    @NotNull
    /* renamed from: t */
    public final AbstractC46506w0<String> m155954t() {
        return this.semcid;
    }

    @NotNull
    public String toString() {
        return "PropertyMarketingInfoInput(affcid=" + this.affcid + ", afflid=" + this.afflid + ", afmcid=" + this.afmcid + ", brandcid=" + this.brandcid + ", emlcid=" + this.emlcid + ", emldtl=" + this.emldtl + ", gclid=" + this.gclid + ", icmcid=" + this.icmcid + ", icmdtl=" + this.icmdtl + ", k_user_id=" + this.k_user_id + ", kword=" + this.kword + ", lnkloc=" + this.lnkloc + ", marketingChannels=" + this.marketingChannels + ", marketingPrices=" + this.marketingPrices + ", mctc=" + this.mctc + ", mdpcid=" + this.mdpcid + ", mdpdtl=" + this.mdpdtl + ", olacid=" + this.olacid + ", oladtl=" + this.oladtl + ", semcid=" + this.semcid + ", semdtl=" + this.semdtl + ", seocid=" + this.seocid + ")";
    }

    @NotNull
    /* renamed from: u */
    public final AbstractC46506w0<String> m155955u() {
        return this.semdtl;
    }

    @NotNull
    /* renamed from: v */
    public final AbstractC46506w0<String> m155956v() {
        return this.seocid;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PropertyMarketingInfoInput(@NotNull AbstractC46506w0<String> affcid, @NotNull AbstractC46506w0<String> afflid, @NotNull AbstractC46506w0<String> afmcid, @NotNull AbstractC46506w0<String> brandcid, @NotNull AbstractC46506w0<String> emlcid, @NotNull AbstractC46506w0<String> emldtl, @NotNull AbstractC46506w0<String> gclid, @NotNull AbstractC46506w0<String> icmcid, @NotNull AbstractC46506w0<String> icmdtl, @NotNull AbstractC46506w0<String> k_user_id, @NotNull AbstractC46506w0<String> kword, @NotNull AbstractC46506w0<String> lnkloc, @NotNull AbstractC46506w0<? extends List<PropertyMarketingTagInput>> marketingChannels, @NotNull AbstractC46506w0<? extends List<PropertyMarketingTagInput>> marketingPrices, @NotNull AbstractC46506w0<Integer> mctc, @NotNull AbstractC46506w0<String> mdpcid, @NotNull AbstractC46506w0<String> mdpdtl, @NotNull AbstractC46506w0<String> olacid, @NotNull AbstractC46506w0<String> oladtl, @NotNull AbstractC46506w0<String> semcid, @NotNull AbstractC46506w0<String> semdtl, @NotNull AbstractC46506w0<String> seocid) {
        Intrinsics.checkNotNullParameter(affcid, "affcid");
        Intrinsics.checkNotNullParameter(afflid, "afflid");
        Intrinsics.checkNotNullParameter(afmcid, "afmcid");
        Intrinsics.checkNotNullParameter(brandcid, "brandcid");
        Intrinsics.checkNotNullParameter(emlcid, "emlcid");
        Intrinsics.checkNotNullParameter(emldtl, "emldtl");
        Intrinsics.checkNotNullParameter(gclid, "gclid");
        Intrinsics.checkNotNullParameter(icmcid, "icmcid");
        Intrinsics.checkNotNullParameter(icmdtl, "icmdtl");
        Intrinsics.checkNotNullParameter(k_user_id, "k_user_id");
        Intrinsics.checkNotNullParameter(kword, "kword");
        Intrinsics.checkNotNullParameter(lnkloc, "lnkloc");
        Intrinsics.checkNotNullParameter(marketingChannels, "marketingChannels");
        Intrinsics.checkNotNullParameter(marketingPrices, "marketingPrices");
        Intrinsics.checkNotNullParameter(mctc, "mctc");
        Intrinsics.checkNotNullParameter(mdpcid, "mdpcid");
        Intrinsics.checkNotNullParameter(mdpdtl, "mdpdtl");
        Intrinsics.checkNotNullParameter(olacid, "olacid");
        Intrinsics.checkNotNullParameter(oladtl, "oladtl");
        Intrinsics.checkNotNullParameter(semcid, "semcid");
        Intrinsics.checkNotNullParameter(semdtl, "semdtl");
        Intrinsics.checkNotNullParameter(seocid, "seocid");
        this.affcid = affcid;
        this.afflid = afflid;
        this.afmcid = afmcid;
        this.brandcid = brandcid;
        this.emlcid = emlcid;
        this.emldtl = emldtl;
        this.gclid = gclid;
        this.icmcid = icmcid;
        this.icmdtl = icmdtl;
        this.k_user_id = k_user_id;
        this.kword = kword;
        this.lnkloc = lnkloc;
        this.marketingChannels = marketingChannels;
        this.marketingPrices = marketingPrices;
        this.mctc = mctc;
        this.mdpcid = mdpcid;
        this.mdpdtl = mdpdtl;
        this.olacid = olacid;
        this.oladtl = oladtl;
        this.semcid = semcid;
        this.semdtl = semdtl;
        this.seocid = seocid;
    }

    public /* synthetic */ PropertyMarketingInfoInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, AbstractC46506w0 abstractC46506w011, AbstractC46506w0 abstractC46506w012, AbstractC46506w0 abstractC46506w013, AbstractC46506w0 abstractC46506w014, AbstractC46506w0 abstractC46506w015, AbstractC46506w0 abstractC46506w016, AbstractC46506w0 abstractC46506w017, AbstractC46506w0 abstractC46506w018, AbstractC46506w0 abstractC46506w019, AbstractC46506w0 abstractC46506w020, AbstractC46506w0 abstractC46506w021, AbstractC46506w0 abstractC46506w022, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w09, (i14 & 512) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w010, (i14 & 1024) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w011, (i14 & 2048) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w012, (i14 & 4096) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w013, (i14 & Segment.SIZE) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w014, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w015, (i14 & 32768) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w016, (i14 & 65536) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w017, (i14 & 131072) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w018, (i14 & 262144) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w019, (i14 & 524288) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w020, (i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w021, (i14 & 2097152) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w022);
    }
}
