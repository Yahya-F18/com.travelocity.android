package sf0;

import bi0.EnumC6596d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.C41405k;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultFirstPartyHostHeaderTypeResolver.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0018\u001a\u00020\u00172\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002H\u0000¢\u0006\u0004\b\u0018\u0010\bRH\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00022\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lsf0/a;", "Lsf0/b;", "", "", "", "Lbi0/d;", "hosts", "<init>", "(Ljava/util/Map;)V", "Lokhttp3/HttpUrl;", "url", "", "d", "(Lokhttp3/HttpUrl;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lokhttp3/HttpUrl;)Ljava/util/Set;", "b", "()Ljava/util/Set;", "isEmpty", "()Z", "hostsWithHeaderTypes", "", "e", "<set-?>", "Ljava/util/Map;", "getKnownHosts$dd_sdk_android_core_release", "()Ljava/util/Map;", "knownHosts", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sf0.a */
/* loaded from: classes17.dex */
public final class C68648a implements InterfaceC68649b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Map<String, ? extends Set<? extends EnumC6596d>> knownHosts;

    public C68648a(@NotNull Map<String, ? extends Set<? extends EnumC6596d>> hosts) {
        Intrinsics.checkNotNullParameter(hosts, "hosts");
        Set<Map.Entry<String, ? extends Set<? extends EnumC6596d>>> setEntrySet = hosts.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = str.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Pair pairM122991a = TuplesKt.m122991a(lowerCase, entry.getValue());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        this.knownHosts = linkedHashMap;
    }

    @Override // sf0.InterfaceC68649b
    @NotNull
    /* renamed from: a */
    public Set<EnumC6596d> mo214613a(@NotNull HttpUrl url) {
        Object next;
        Intrinsics.checkNotNullParameter(url, "url");
        String strHost = url.host();
        Set<EnumC6596d> set = (Set) this.knownHosts.get(strHost);
        if (set != null) {
            return set;
        }
        Iterator<T> it = this.knownHosts.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C41405k.m130421z(strHost, TypeaheadConstants.DOT_VALUE + ((Map.Entry) next).getKey(), false, 2, null)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        Set<EnumC6596d> set2 = entry != null ? (Set) entry.getValue() : null;
        if (set2 != null) {
            return set2;
        }
        Set<EnumC6596d> set3 = (Set) this.knownHosts.get("*");
        return set3 == null ? C41081x.m123629e() : set3;
    }

    @Override // sf0.InterfaceC68649b
    @NotNull
    /* renamed from: b */
    public Set<EnumC6596d> mo214614b() {
        return CollectionsKt.m123362v1(C41064g.m123538A(this.knownHosts.values()));
    }

    @Override // sf0.InterfaceC68649b
    /* renamed from: c */
    public boolean mo214615c(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(url);
        if (httpUrl == null) {
            return false;
        }
        return mo214616d(httpUrl);
    }

    @Override // sf0.InterfaceC68649b
    /* renamed from: d */
    public boolean mo214616d(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strHost = url.host();
        Set<String> setKeySet = this.knownHosts.keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return false;
        }
        for (String str : setKeySet) {
            if (Intrinsics.m123810e(str, "*") || Intrinsics.m123810e(strHost, str)) {
                return true;
            }
            if (C41405k.m130421z(strHost, TypeaheadConstants.DOT_VALUE + str, false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public final void m214617e(@NotNull Map<String, ? extends Set<? extends EnumC6596d>> hostsWithHeaderTypes) {
        Intrinsics.checkNotNullParameter(hostsWithHeaderTypes, "hostsWithHeaderTypes");
        Map<String, ? extends Set<? extends EnumC6596d>> map = this.knownHosts;
        Set<Map.Entry<String, ? extends Set<? extends EnumC6596d>>> setEntrySet = hostsWithHeaderTypes.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = str.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Pair pairM122991a = TuplesKt.m122991a(lowerCase, entry.getValue());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        this.knownHosts = C41077t.m123597q(map, linkedHashMap);
    }

    @Override // sf0.InterfaceC68649b
    public boolean isEmpty() {
        return this.knownHosts.isEmpty();
    }
}
