package com.p063eg.clickstream.serde;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.MatchGroupCollection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* compiled from: VersionParser.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/eg/clickstream/serde/VersionParser;", "", "()V", "SEMVER_PATTERN", "", "parseMajorVersion", "version", "eg-clickstream-event-experience-api-serde"}, m122961k = 1, m122962mv = {1, 7, 1}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class VersionParser {

    @NotNull
    public static final VersionParser INSTANCE = new VersionParser();

    @NotNull
    private static final String SEMVER_PATTERN = "^(0|[1-9]\\d*)\\.(0|[1-9]\\d*)\\.(0|[1-9]\\d*)(?:-((?:0|[1-9]\\d*|\\d*[a-zA-Z-][0-9a-zA-Z-]*)(?:\\.(?:0|[1-9]\\d*|\\d*[a-zA-Z-][0-9a-zA-Z-]*))*))?(?:\\+([0-9a-zA-Z-]+(?:\\.[0-9a-zA-Z-]+)*))?$";

    private VersionParser() {
    }

    public final String parseMajorVersion(@NotNull String version) {
        MatchGroupCollection groups;
        MatchGroup matchGroup;
        Intrinsics.checkNotNullParameter(version, "version");
        MatchResult matchResultM130252g = new Regex(SEMVER_PATTERN).m130252g(version);
        if (matchResultM130252g == null || (groups = matchResultM130252g.getGroups()) == null || (matchGroup = groups.get(1)) == null) {
            return null;
        }
        return matchGroup.getValue();
    }
}
