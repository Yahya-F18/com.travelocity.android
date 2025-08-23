package kotlin.p385io;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FileTreeWalk.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lkotlin/io/FileWalkDirection;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class FileWalkDirection {

    /* renamed from: d */
    public static final FileWalkDirection f160224d = new FileWalkDirection("TOP_DOWN", 0);

    /* renamed from: e */
    public static final FileWalkDirection f160225e = new FileWalkDirection("BOTTOM_UP", 1);

    /* renamed from: f */
    public static final /* synthetic */ FileWalkDirection[] f160226f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f160227g;

    static {
        FileWalkDirection[] fileWalkDirectionArrM123716a = m123716a();
        f160226f = fileWalkDirectionArrM123716a;
        f160227g = EnumEntriesKt.m123683a(fileWalkDirectionArrM123716a);
    }

    public FileWalkDirection(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ FileWalkDirection[] m123716a() {
        return new FileWalkDirection[]{f160224d, f160225e};
    }

    public static FileWalkDirection valueOf(String str) {
        return (FileWalkDirection) Enum.valueOf(FileWalkDirection.class, str);
    }

    public static FileWalkDirection[] values() {
        return (FileWalkDirection[]) f160226f.clone();
    }
}
