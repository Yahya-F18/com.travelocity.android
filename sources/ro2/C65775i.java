package ro2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LegData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lro2/h;", "Lmd0/j51;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lro2/h;)Lmd0/j51;", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ro2.i */
/* loaded from: classes2.dex */
public final class C65775i {
    /* JADX WARN: Removed duplicated region for block: B:25:0x006a A[PHI: r0
  0x006a: PHI (r0v16 java.lang.String) = (r0v7 java.lang.String), (r0v20 java.lang.String) binds: [B:32:0x007e, B:23:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a6  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final md0.FlightsJourneyCriteriaInput m206401a(@org.jetbrains.annotations.NotNull ro2.LegData r14) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            ma.w0$b r0 = ma.AbstractC46506w0.INSTANCE
            ke.z r1 = r14.getEndDate()
            r2 = 0
            if (r1 == 0) goto L20
            md0.fc0 r3 = new md0.fc0
            int r4 = r1.getDay()
            int r5 = r1.getMonth()
            int r1 = r1.getYear()
            r3.<init>(r4, r5, r1)
            goto L21
        L20:
            r3 = r2
        L21:
            ma.w0 r5 = r0.m146519c(r3)
            ke.z r0 = r14.getStartDate()
            if (r0 == 0) goto L3e
            md0.fc0 r1 = new md0.fc0
            int r3 = r0.getDay()
            int r4 = r0.getMonth()
            int r0 = r0.getYear()
            r1.<init>(r3, r4, r0)
        L3c:
            r6 = r1
            goto L45
        L3e:
            md0.fc0 r1 = new md0.fc0
            r0 = 0
            r1.<init>(r0, r0, r0)
            goto L3c
        L45:
            com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 r0 = r14.getDestination()
            java.lang.String r1 = ""
            if (r0 == 0) goto L6c
            com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.HierarchyInfo r0 = r0.getHierarchyInfo()
            if (r0 == 0) goto L6c
            com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Airport r0 = r0.getAirport()
            if (r0 == 0) goto L6c
            java.lang.String r0 = r0.getAirportCode()
            if (r0 == 0) goto L6c
            int r3 = r0.length()
            if (r3 <= 0) goto L66
            goto L67
        L66:
            r0 = r2
        L67:
            if (r0 != 0) goto L6a
            goto L6c
        L6a:
            r7 = r0
            goto L81
        L6c:
            com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 r0 = r14.getDestination()
            if (r0 == 0) goto L7d
            com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames r0 = r0.getRegionNames()
            if (r0 == 0) goto L7d
            java.lang.String r0 = r0.getAnyDetailedRegionName()
            goto L7e
        L7d:
            r0 = r2
        L7e:
            if (r0 != 0) goto L6a
            r7 = r1
        L81:
            com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 r0 = r14.getOrigin()
            if (r0 == 0) goto La6
            com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.HierarchyInfo r0 = r0.getHierarchyInfo()
            if (r0 == 0) goto La6
            com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Airport r0 = r0.getAirport()
            if (r0 == 0) goto La6
            java.lang.String r0 = r0.getAirportCode()
            if (r0 == 0) goto La6
            int r3 = r0.length()
            if (r3 <= 0) goto La0
            goto La1
        La0:
            r0 = r2
        La1:
            if (r0 != 0) goto La4
            goto La6
        La4:
            r10 = r0
            goto Lbb
        La6:
            com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 r14 = r14.getOrigin()
            if (r14 == 0) goto Lb6
            com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames r14 = r14.getRegionNames()
            if (r14 == 0) goto Lb6
            java.lang.String r2 = r14.getAnyDetailedRegionName()
        Lb6:
            if (r2 != 0) goto Lba
            r10 = r1
            goto Lbb
        Lba:
            r10 = r2
        Lbb:
            md0.j51 r4 = new md0.j51
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 88
            r13 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ro2.C65775i.m206401a(ro2.h):md0.j51");
    }
}
