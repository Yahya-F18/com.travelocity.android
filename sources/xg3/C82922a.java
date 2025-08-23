package xg3;

import ah3.EnumC1008a;
import bt2.EnumC7011i;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.android.core.template.models.TemplateComponent;
import fh3.CollectionCarouselConfig;
import fh3.EnumC27296d;
import fh3.EnumC27297e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.PageContextInput;
import md0.t10;
import org.jetbrains.annotations.NotNull;
import xs2.EnumC83959j;
import yg3.InterfaceC85419a;

/* compiled from: MerchandisingComponentMapper.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u0004\u0018\u00010\t*\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ;\u0010\u0014\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u0012*\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0019\u001a\u00020\u0010*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006*\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u001d*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020 *\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b!\u0010\"R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010#¨\u0006%"}, m122960d2 = {"Lxg3/a;", "", "<init>", "()V", "", "pageName", "", "Lcom/eg/android/core/template/models/TemplateComponent;", "components", "Lyg3/a;", "g", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", PhoneLaunchActivity.TAG, "(Lcom/eg/android/core/template/models/TemplateComponent;Ljava/lang/String;)Lyg3/a;", "contentTopic", "strategy", "Lfh3/a;", "config", "", "isGrid", "d", "(Ljava/lang/String;Ljava/lang/String;Lfh3/a;Ljava/lang/String;Z)Lyg3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/Map;)Lfh3/a;", "b", "(Ljava/util/List;)Ljava/util/List;", "Lbt2/i;", "h", "(Ljava/lang/String;)Lbt2/i;", "Lxs2/j;", "i", "(Ljava/lang/String;)Lxs2/j;", "Ljava/util/List;", "sectionsAllowed", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xg3.a */
/* loaded from: classes6.dex */
public final class C82922a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<String> sectionsAllowed;

    public C82922a() {
        EnumEntries<EnumC27296d> enumEntriesM81161b = EnumC27296d.m81161b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(enumEntriesM81161b, 10));
        Iterator<EnumC27296d> it = enumEntriesM81161b.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        this.sectionsAllowed = arrayList;
    }

    /* renamed from: e */
    public static /* synthetic */ InterfaceC85419a m261760e(C82922a c82922a, String str, String str2, CollectionCarouselConfig collectionCarouselConfig, String str3, boolean z14, int i14, Object obj) {
        if ((i14 & 16) != 0) {
            z14 = false;
        }
        return c82922a.m261764d(str, str2, collectionCarouselConfig, str3, z14);
    }

    /* renamed from: a */
    public final boolean m261761a(Object obj) {
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            return Boolean.parseBoolean((String) obj);
        }
        return false;
    }

    /* renamed from: b */
    public final List<TemplateComponent> m261762b(List<TemplateComponent> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (this.sectionsAllowed.contains(((TemplateComponent) obj).getType())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public final CollectionCarouselConfig m261763c(Map<String, ? extends Object> map) {
        AbstractC46506w0.Present presentM146518b;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present presentM146518b2 = companion.m146518b(Boolean.valueOf(m261761a(map != null ? map.get("hideCollectionHeaderTitle") : null)));
        AbstractC46506w0.Present presentM146518b3 = companion.m146518b(Boolean.valueOf(m261761a(map != null ? map.get("hideCollectionHeaderSubtitle") : null)));
        AbstractC46506w0.Present presentM146518b4 = companion.m146518b(Boolean.valueOf(m261761a(map != null ? map.get("hideCollectionHeaderDescription") : null)));
        AbstractC46506w0.Present presentM146518b5 = companion.m146518b(Boolean.valueOf(m261761a(map != null ? map.get("hideCollectionSummary") : null)));
        AbstractC46506w0.Present presentM146518b6 = companion.m146518b(Boolean.valueOf(m261761a(map != null ? map.get("hideCollectionTermsAndConditions") : null)));
        Object obj = map != null ? map.get("collectionItemClickThrough") : null;
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || (presentM146518b = companion.m146518b(new PageContextInput(companion.m146518b(t10.INSTANCE.m158323a(str)), null, null, 6, null))) == null) {
            presentM146518b = companion.m146518b(new PageContextInput(null, null, null, 7, null));
        }
        return new CollectionCarouselConfig(presentM146518b2, presentM146518b3, presentM146518b4, presentM146518b5, presentM146518b6, presentM146518b);
    }

    /* renamed from: d */
    public final InterfaceC85419a m261764d(String contentTopic, String strategy, CollectionCarouselConfig config, String pageName, boolean isGrid) {
        if (Intrinsics.m123810e(strategy, EnumC27297e.f100343e.getValue())) {
            return isGrid ? new InterfaceC85419a.CollectionLodgingList(null, pageName, contentTopic, config, null, 17, null) : new InterfaceC85419a.CollectionLodgingCarousel(null, pageName, contentTopic, config, null, 17, null);
        }
        if (Intrinsics.m123810e(strategy, EnumC27297e.f100344f.getValue())) {
            return new InterfaceC85419a.DiscoveryPackageModule(null, pageName, contentTopic, config, null, 17, null);
        }
        if (Intrinsics.m123810e(strategy, EnumC27297e.f100345g.getValue())) {
            return new InterfaceC85419a.DiscoveryFlightModule(null, pageName, contentTopic, config, null, 17, null);
        }
        return null;
    }

    /* renamed from: f */
    public final InterfaceC85419a m261765f(TemplateComponent templateComponent, String str) {
        Map<String, Object> config = templateComponent.getConfig();
        Object obj = config != null ? config.get("contentTopic") : null;
        String str2 = obj instanceof String ? (String) obj : null;
        Map<String, Object> config2 = templateComponent.getConfig();
        Object obj2 = config2 != null ? config2.get("style") : null;
        String str3 = obj2 instanceof String ? (String) obj2 : null;
        Map<String, Object> config3 = templateComponent.getConfig();
        Object obj3 = config3 != null ? config3.get("strategy") : null;
        String value = obj3 instanceof String ? (String) obj3 : null;
        if (value == null) {
            value = EnumC27297e.f100343e.getValue();
        }
        String type = templateComponent.getType();
        if (Intrinsics.m123810e(type, EnumC1008a.f4919g.getId())) {
            if (str2 != null) {
                return new InterfaceC85419a.TravelContentHeroBanner(null, str, str2, false, null, 25, null);
            }
            return null;
        }
        String str4 = str2;
        if (Intrinsics.m123810e(type, EnumC1008a.f4925m.getId())) {
            if (str4 != null) {
                return new InterfaceC85419a.TravelContentExperienceCard(null, str4, m261768i(str3), null, 9, null);
            }
            return null;
        }
        if (Intrinsics.m123810e(type, EnumC1008a.f4921i.getId())) {
            if (str4 != null) {
                return new InterfaceC85419a.TravelContentText(null, str4, null, m261767h(str3), 5, null);
            }
            return null;
        }
        if (Intrinsics.m123810e(type, EnumC1008a.f4922j.getId())) {
            if (str4 != null) {
                return m261760e(this, str4, value, m261763c(templateComponent.getConfig()), str, false, 16, null);
            }
            return null;
        }
        String str5 = value;
        if (Intrinsics.m123810e(type, EnumC1008a.f4923k.getId())) {
            if (str4 != null) {
                return m261764d(str4, str5, m261763c(templateComponent.getConfig()), str, true);
            }
            return null;
        }
        if (Intrinsics.m123810e(type, EnumC1008a.f4918f.getId())) {
            return new InterfaceC85419a.ProductSearchForm(null, null, 1, null);
        }
        if (Intrinsics.m123810e(type, EnumC1008a.f4920h.getId())) {
            if (str4 != null) {
                return new InterfaceC85419a.ManagedBanner(null, str, str4, 1, null);
            }
            return null;
        }
        if (Intrinsics.m123810e(type, EnumC1008a.f4924l.getId())) {
            if (str4 != null) {
                return new InterfaceC85419a.SignInButton(null, str4, null, 5, null);
            }
            return null;
        }
        if (Intrinsics.m123810e(type, EnumC1008a.f4917e.getId())) {
            return new InterfaceC85419a.LobSelector(null, null, 3, null);
        }
        return null;
    }

    @NotNull
    /* renamed from: g */
    public final List<InterfaceC85419a> m261766g(@NotNull String pageName, @NotNull List<TemplateComponent> components) {
        List<TemplateComponent> children;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(components, "components");
        TemplateComponent templateComponent = (TemplateComponent) CollectionsKt.firstOrNull(components);
        if (templateComponent == null || (children = templateComponent.getChildren()) == null) {
            return C41063f.m123527n();
        }
        List<TemplateComponent> listM261762b = m261762b(children);
        ArrayList arrayList = new ArrayList();
        for (TemplateComponent templateComponent2 : listM261762b) {
            List<TemplateComponent> children2 = templateComponent2 != null ? templateComponent2.getChildren() : null;
            if (children2 == null) {
                children2 = C41063f.m123527n();
            }
            C41068k.m123544E(arrayList, children2);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC85419a interfaceC85419aM261765f = m261765f((TemplateComponent) it.next(), pageName);
            if (interfaceC85419aM261765f != null) {
                arrayList2.add(interfaceC85419aM261765f);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: h */
    public final EnumC7011i m261767h(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1221270899:
                    if (str.equals("header")) {
                        return EnumC7011i.f36600f;
                    }
                    break;
                case 110182:
                    if (str.equals("one")) {
                        return EnumC7011i.f36598d;
                    }
                    break;
                case 115276:
                    if (str.equals("two")) {
                        return EnumC7011i.f36599e;
                    }
                    break;
                case 1052128649:
                    if (str.equals("centered-card")) {
                        return EnumC7011i.f36602h;
                    }
                    break;
                case 1210386106:
                    if (str.equals("sub-header")) {
                        return EnumC7011i.f36601g;
                    }
                    break;
            }
        }
        return EnumC7011i.f36598d;
    }

    /* renamed from: i */
    public final EnumC83959j m261768i(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1085510111) {
                if (iHashCode != 373680073) {
                    if (iHashCode == 1095348279 && str.equals("OnCanvas")) {
                        return EnumC83959j.f346396h;
                    }
                } else if (str.equals("Eyebrow")) {
                    return EnumC83959j.f346395g;
                }
            } else if (str.equals("Default")) {
                return EnumC83959j.f346394f;
            }
        }
        return EnumC83959j.f346394f;
    }
}
