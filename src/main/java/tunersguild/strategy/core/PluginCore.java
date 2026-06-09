package tunersguild.strategy.core;

import ghidra.program.model.listing.Program;
import ghidra.util.Msg;
import tunersguild.strategy.analysis.MapAnalyzer;
import tunersguild.strategy.dependency.DependencyEngine;
import tunersguild.strategy.model.MapModel;
import tunersguild.strategy.pcode.ECUGradePCodeEngine;

import java.util.Map;
import java.util.Objects;

public class PluginCore {
    private final Program program;
    private final MapAnalyzer mapAnalyzer;
    private final DependencyEngine dependencyEngine;
    private final ECUGradePCodeEngine pcodeEngine;
    private Map<String, MapModel> discoveredMaps;

    public PluginCore(Program program) {
        this.program = Objects.requireNonNull(program, "Program cannot be null");
        this.mapAnalyzer = new MapAnalyzer(program);
        this.dependencyEngine = new DependencyEngine(program);
        this.pcodeEngine = new ECUGradePCodeEngine(program);
    }

    public void initialize() {
        Msg.info(this, "Initializing TunersGuild Strategy Explorer...");
        discoverMaps();
        buildDependencies();
    }

    private void discoverMaps() {
        Msg.info(this, "Discovering ECU maps...");
        discoveredMaps = mapAnalyzer.analyzeAllMaps();
        Msg.info(this, "Found " + discoveredMaps.size() + " maps");
    }

    private void buildDependencies() {
        Msg.info(this, "Building dependency graph...");
        dependencyEngine.buildDependencyGraph(discoveredMaps);
        Msg.info(this, "Dependency graph built");
    }

    public Map<String, MapModel> getDiscoveredMaps() {
        return discoveredMaps;
    }

    public MapAnalyzer getMapAnalyzer() {
        return mapAnalyzer;
    }

    public DependencyEngine getDependencyEngine() {
        return dependencyEngine;
    }

    public ECUGradePCodeEngine getPcodeEngine() {
        return pcodeEngine;
    }

    public void cleanup() {
        pcodeEngine.close();
        dependencyEngine.close();
    }
}
