# Install the required packages (Only install those *strictly* necessary for this code)
install.packages(c("igraphdata", "igraph"))
# Note: cluster, sna, and knitr are not strictly needed for the operations below.

# Load the necessary libraries 
library(igraphdata) 
library(igraph) 

# Load the dataset 
data(karate) 

# Print the karate dataset (Use print() instead of print_all())
print(karate) 

# Set seed for reproducibility 
set.seed(12) 

# Plot the karate graph 
plot(karate, main = "Karate Graph: Original") 

# Create a layout using Fruchterman-Reingold algorithm 
layout.0 <- layout.fruchterman.reingold(karate) 

# Plot the karate graph with the specified layout and edge arrow size 
# The karate graph is directed, so arrow size makes sense here.
plot(karate, layout = layout.0, edge.arrow.size = 0.5, main = "Karate Graph: F-R Layout") 

# Convert the karate graph to an undirected graph.
# Using mode = "each" is a common way to drop direction while keeping all edges.
karate_und <- as.undirected(karate, mode = "each") 

# Remove isolated vertices from the karate graph 
# Use the simpler degree() function once igraph is loaded
karate_no_iso <- delete.vertices(karate_und, V(karate_und)[degree(karate_und) == 0]) 

# Perform community detection using edge betweenness 
karate_comm_eb <- edge.betweenness.community(karate_no_iso, modularity = TRUE) 

# Plot the community structure 
# The plot function for community objects automatically colors the nodes.
plot(karate_comm_eb, karate_no_iso, main = "Community Structure (Edge Betweenness)") 

# Convert the community structure to a dendrogram 
# use.modularity = TRUE is generally the default and works for this algorithm
karate_comm_dend <- as.dendrogram(karate_comm_eb, use.modularity = TRUE) 

# Plot the dendrogram 
plot(karate_comm_dend, main = "Community Dendrogram")